package com.example.spring_boot_starter_architecture.playground.repository;

import com.example.spring_boot_starter_architecture.playground.entity.Employee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @AfterEach
    void tearDown() {
        employeeRepository.deleteAll();
    }

    @Test
    void shouldReturnTrueWhenEmployeeWithSameFirstAndLastNameExists() {
//        Given
        Employee employee = new Employee("Shivam", "Patel");
        employeeRepository.save(employee);

//        When
        boolean result = employeeRepository.existsByFullName(employee.getFirstName(), employee.getLastName());

//        Then
        assertThat(result).isTrue();
    }

    @Test
    void shouldReturnFalseWhenEmployeeWithSameFirstAndLastNameExists() {
//        When
        boolean result = employeeRepository.existsByFullName("FirstName", "LastName");

//        Then
        assertThat(result).isFalse();
    }

}