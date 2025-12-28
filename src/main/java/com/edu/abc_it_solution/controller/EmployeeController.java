package com.edu.abc_it_solution.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edu.abc_it_solution.common.ApiResponse;
import com.edu.abc_it_solution.dto.EmployeeDTO;
import com.edu.abc_it_solution.dto.EmployeeResDTO;
import com.edu.abc_it_solution.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/employees")
@RequiredArgsConstructor
public class EmployeeController {
    
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createEmployee(@RequestBody @Validated EmployeeDTO employee) {
        employeeService.createEmployee(employee);
        return ResponseEntity.ok(ApiResponse.success(null, "Employee created successfully"));
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<EmployeeResDTO>>> getAllEmployees() {
        List<EmployeeResDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(ApiResponse.success(employees, "Employees retrieved successfully"));
    }

    @GetMapping("/getById")
    public ResponseEntity<ApiResponse<EmployeeResDTO>> getEmployeeById(@RequestParam Long empId) {
        EmployeeResDTO employee = employeeService.getEmployeeById(empId);
        return ResponseEntity.ok(ApiResponse.success(employee, "Employee retrieved successfully"));
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<EmployeeDTO>> updateEmployee(@RequestParam Long empId, @RequestBody @Validated EmployeeDTO employee) {
        EmployeeDTO updatedEmployee = employeeService.updateEmployee(empId, employee);
        return ResponseEntity.ok(ApiResponse.success(updatedEmployee, "Employee updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@RequestParam Long empId) {
        employeeService.deleteEmployee(empId);
        return ResponseEntity.ok(ApiResponse.success(null, "Employee deleted successfully"));
    }

}
