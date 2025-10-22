package com.example.spring_boot_starter_architecture.playground.services.impl;

import com.example.spring_boot_starter_architecture.playground.dto.EmployeeDto;
import com.example.spring_boot_starter_architecture.playground.entity.Employee;
import com.example.spring_boot_starter_architecture.playground.repository.EmployeeRepository;
import com.example.spring_boot_starter_architecture.playground.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getEmployeeList() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee addEmployee(EmployeeDto employee) {
        return employeeRepository.save(new Employee(employee.getFirstName(), employee.getLastName()));
    }

    @Override
    public String employeeAlreadyExists(Employee employee) {
        boolean isExists = employeeRepository.existsByFullName(employee.getFirstName(), employee.getLastName());

        if(isExists) {
            throw new RuntimeException("Employee data already exists.");
        }

        return "Employee data not exists.";
    }

}
