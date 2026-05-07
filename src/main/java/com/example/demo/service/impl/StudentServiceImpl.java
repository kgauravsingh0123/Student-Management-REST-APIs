package com.example.demo.service.impl;

import com.example.demo.dto.AddStudentRequestDto;
import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

     private final StudentRepository studentRepository;
     private final ModelMapper modelMapper;
     @Override
     public List<StudentDto> getAllStudents(){
         List<Student> students=studentRepository.findAll();
        return students.stream()
                .map(student -> modelMapper.map(student,StudentDto.class))
                .toList();

     }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student= studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("not found with this "+id));
           return modelMapper.map(student,StudentDto.class);
     }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
         Student newStudent=modelMapper.map(addStudentRequestDto,Student.class);
         Student student=studentRepository.save(newStudent);
         return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student doesnt exist by this id :"+id);
        }
        studentRepository.deleteById(id);
     }

    @Override
    public StudentDto updateStudent(Long id,AddStudentRequestDto addStudentRequestDto) {
        Student student= studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("not found with this "+id));
              modelMapper.map(addStudentRequestDto,student);
              student= studentRepository.save(student);
              return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto upadatePartialStudent(Long id, Map<String, Object> updates) {
        Student student= studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("not found with this "+id));
               updates.forEach((field,value)->{
                   switch (field){
                       case "name":
                           student.setName((String) value);
                           break;
                       case "email":
                           student.setEmail((String) value);
                           break;
                       default: throw new IllegalArgumentException("field not foind");
                   }
               });
        Student student1= studentRepository.save(student);
        return modelMapper.map(student1,StudentDto.class);
    }

}
