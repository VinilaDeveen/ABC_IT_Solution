package com.edu.abc_it_solution.dto;

import lombok.Data;

@Data
public class EmployeeResDTO {
    private Long employeeId;
    private String employeeName;
    private String email;
    
    private String city;
    private String departmentName;
    private Double salary;
}
