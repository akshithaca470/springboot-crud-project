package com.learnwithiftekar.spring_boot_rest_api.services;

import com.learnwithiftekar.spring_boot_rest_api.dto.EmployeeDto;
import com.learnwithiftekar.spring_boot_rest_api.model.Employee;
import com.learnwithiftekar.spring_boot_rest_api.model.Product;
import com.learnwithiftekar.spring_boot_rest_api.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;


    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    //get all the product
    public List<Employee> getAllEmployee(){

        return employeeRepository.findAll();
    }


    public Employee createEmployee(EmployeeDto dto) {
        Employee employee=new Employee();
        employee.setName(dto.getName());
        employee.setDesignation((dto.getDesignation()));
        return employeeRepository.save(employee);
    }

}
