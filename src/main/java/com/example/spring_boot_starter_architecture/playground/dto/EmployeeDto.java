package com.example.spring_boot_starter_architecture.playground.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class EmployeeDto {
    private String firstName;

    private String lastName;
}
