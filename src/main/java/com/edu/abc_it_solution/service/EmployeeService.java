package com.edu.abc_it_solution.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edu.abc_it_solution.dto.EmployeeDTO;
import com.edu.abc_it_solution.dto.EmployeeResDTO;


@Service
public interface EmployeeService {
    void createEmployee(EmployeeDTO employee);
    List<EmployeeResDTO> getAllEmployees();
    EmployeeResDTO getEmployeeById(Long empId);
    EmployeeDTO updateEmployee(Long empId, EmployeeDTO employee);
    void deleteEmployee(Long empId);

}