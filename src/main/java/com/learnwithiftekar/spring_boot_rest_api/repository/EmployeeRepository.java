package com.learnwithiftekar.spring_boot_rest_api.repository;

import com.learnwithiftekar.spring_boot_rest_api.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public  interface EmployeeRepository extends JpaRepository<Employee,Long> {


}
