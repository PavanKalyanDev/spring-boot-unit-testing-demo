package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;

@Service
public class EmployeeService {
	public List<Employee> getAllEmployees() {
        return List.of(
            new Employee(1L, "John Doe"),
            new Employee(2L, "Jane Smith")
        );
    }

    public Employee getEmployeeById(Long id) {
        if (id == 1L) return new Employee(1L, "John Doe");
        return null; // Not found
    }
	
	
}
