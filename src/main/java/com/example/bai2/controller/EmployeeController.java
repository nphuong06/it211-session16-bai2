package com.example.bai2.controller;

import com.example.bai2.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @GetMapping
    public List<Employee> getEmployees() {
        return List.of(
                Employee.builder().id(1L).fullName("John Doe").salary(50000.0).build(),
                Employee.builder().id(2L).fullName("Jane Doe").salary(60000.0).build(),
                Employee.builder().id(3L).fullName("Peter Smith").salary(40000.0).build()
        );
    }
}
