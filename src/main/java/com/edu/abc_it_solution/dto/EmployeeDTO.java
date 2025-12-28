package com.edu.abc_it_solution.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class EmployeeDTO {
    private Long employeeId;

    @NotBlank(message = "Employee name is required")
    private String employeeName;

    @NotBlank(message = "Email is required")
    private String email;
    
    private String city;

    @NotNull(message = "Department ID is required")
    private Long departmentId;

    @Positive(message = "Salary must be positive")
    private Double salary;
}