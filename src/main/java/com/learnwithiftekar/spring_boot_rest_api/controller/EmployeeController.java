package com.learnwithiftekar.spring_boot_rest_api.controller;

import com.learnwithiftekar.spring_boot_rest_api.dto.EmployeeDto;
import com.learnwithiftekar.spring_boot_rest_api.model.Employee;
import com.learnwithiftekar.spring_boot_rest_api.model.Product;
import com.learnwithiftekar.spring_boot_rest_api.services.EmployeeService;
import com.learnwithiftekar.spring_boot_rest_api.services.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping
    public List<Employee> getAllEmployees(){

        return employeeService.getAllEmployee();

    }

    @PostMapping
    public Employee saveEmployee(@RequestBody EmployeeDto dto){
        return employeeService.createEmployee(dto);
    }
}
