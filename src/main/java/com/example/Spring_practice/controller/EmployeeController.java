package com.example.Spring_practice.controller;


import com.example.Spring_practice.Entity.Employee;
import com.example.Spring_practice.service.EmployeService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/employee")

@AllArgsConstructor
public class EmployeeController {

    private final EmployeService employeService;

    @GetMapping
    public ResponseEntity<List<Employee>>getAllEmployee()
    {
        return ResponseEntity.ok(employeService.getAllEmployee());
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee)
    {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeService.saveEmployee(employee));
    }
}
