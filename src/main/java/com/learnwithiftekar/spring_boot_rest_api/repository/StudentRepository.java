package com.learnwithiftekar.spring_boot_rest_api.repository;

import com.learnwithiftekar.spring_boot_rest_api.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {


}
