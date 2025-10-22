package com.example.spring_boot_starter_architecture.playground.services.impl;

import com.example.spring_boot_starter_architecture.playground.dto.EmployeeDto;
import com.example.spring_boot_starter_architecture.playground.entity.Employee;
import com.example.spring_boot_starter_architecture.playground.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Captor
    ArgumentCaptor<Employee> employeeCaptor;

    @Test
    void addEmployee() {
//        Given
        EmployeeDto employeeDto = new EmployeeDto("Shivam", "Patel");

//        When
        employeeService.addEmployee(employeeDto);

//        Then
        then(employeeRepository).should().save(employeeCaptor.capture());
        Employee captured = employeeCaptor.getValue();

        assertEquals("Shivam", captured.getFirstName());
        assertEquals("Patel", captured.getLastName());
    }

    @Test
    void getEmployeeList() {
//        Given
        List<Employee> employees = List.of(new Employee("Shivam", "Patel"));
        when(employeeService.getEmployeeList()).thenReturn(employees);

//        When
        List<Employee> result = employeeService.getEmployeeList();

//        Then
        then(employeeRepository).should().findAll();
        assertEquals(employees, result);
    }

    @Test
    void shouldReturnExceptionDataAlreadyExists() {
//        Given
        Employee employee = new Employee("Shivam", "Patel");

//        When
        when(employeeRepository.existsByFullName(employee.getFirstName(), employee.getLastName())).thenReturn(true);

//        Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            employeeService.employeeAlreadyExists(employee);
        });
        assertEquals("Employee data already exists.", exception.getMessage());

    }

    @Test
    void shouldReturnEmployeeDataNotExists() {
//        Given
        Employee employee = new Employee("Shivam", "Patel");

//        When
        when(employeeRepository.existsByFullName(employee.getFirstName(), employee.getLastName())).thenReturn(false);

//        Then
        String result = employeeService.employeeAlreadyExists(employee);
        assertThat(result).isEqualTo("Employee data not exists.");
    }

}