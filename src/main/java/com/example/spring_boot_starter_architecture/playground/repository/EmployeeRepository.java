package com.example.spring_boot_starter_architecture.playground.repository;

import com.example.spring_boot_starter_architecture.playground.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN TRUE ELSE FALSE END FROM Employee e WHERE e.firstName = :firstName AND e.lastName = :lastName")
    boolean existsByFullName(@Param("firstName") String firstName, @Param("lastName") String lastName);
}
