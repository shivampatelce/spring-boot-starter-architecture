package com.example.spring_boot_starter_architecture.playground.services;

import com.example.spring_boot_starter_architecture.playground.dto.EmployeeDto;
import com.example.spring_boot_starter_architecture.playground.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getEmployeeList();

    Employee addEmployee(EmployeeDto employee);

    String employeeAlreadyExists(Employee employee);
}
