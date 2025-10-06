package com.learnwithiftekar.spring_boot_rest_api.services;


import com.learnwithiftekar.spring_boot_rest_api.dto.StudentDto;
import com.learnwithiftekar.spring_boot_rest_api.model.Student;
import com.learnwithiftekar.spring_boot_rest_api.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository ){
        this.studentRepository=studentRepository;
    }



    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public Student createStudent(@RequestBody StudentDto dto){
        Student student=new Student();
        student.setName(dto.getName());
        student.setCourse(dto.getCourse());
        return studentRepository.save(student);
    }

    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }
}
