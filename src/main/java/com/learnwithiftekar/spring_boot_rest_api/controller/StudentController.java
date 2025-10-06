package com.learnwithiftekar.spring_boot_rest_api.controller;

import com.learnwithiftekar.spring_boot_rest_api.dto.StudentDto;
import com.learnwithiftekar.spring_boot_rest_api.model.Product;
import com.learnwithiftekar.spring_boot_rest_api.model.Student;
import com.learnwithiftekar.spring_boot_rest_api.repository.StudentRepository;
import com.learnwithiftekar.spring_boot_rest_api.services.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/Student")

public class StudentController {
    private  final StudentService studentService ;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @GetMapping
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();

    }

    @PostMapping
    public Student saveDetails(@RequestBody StudentDto dto){
        return studentService.createStudent(dto);

    }


    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        Student student = studentService.getStudentById(id)
                .orElseThrow(
                        () -> new RuntimeException("Student Not Found")
                );
        return ResponseEntity.ok(student);
    }


}
