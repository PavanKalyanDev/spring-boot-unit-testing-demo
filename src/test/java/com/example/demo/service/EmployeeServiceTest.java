package com.example.demo.service;

// ← JUnit 5 assertions
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.Service.EmployeeService;
import com.example.demo.model.Employee;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {  // ← 'class' is fine for tests

    @InjectMocks
    private EmployeeService employeeService;  // ← Correct package (lowercase 'service')

    @Test
    void getAllEmployees_ShouldReturnTwoEmployees() {
        List<Employee> result = employeeService.getAllEmployees();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals("John Doe", result.get(0).getName());
        assertEquals("Jane Smith", result.get(1).getName());
    }

    @Test
    void getEmployeeById_WithValidId_ShouldReturnEmployee() {
        Employee result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("John Doe", result.getName());
    }

    @Test
    void getEmployeeById_WithInvalidId_ShouldReturnNull() {
        Employee result = employeeService.getEmployeeById(999L);

        assertNull(result);
    }
}