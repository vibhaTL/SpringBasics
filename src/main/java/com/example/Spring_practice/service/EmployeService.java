package com.example.Spring_practice.service;

import com.example.Spring_practice.Entity.Employee;
import com.example.Spring_practice.Repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeService {

    private final EmployeeRepo employeeRepo;

    public EmployeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public List<Employee> getAllEmployee()
    {
        return employeeRepo.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }
}
