package com.edu.abc_it_solution.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edu.abc_it_solution.common.ApiResponse;
import com.edu.abc_it_solution.dto.DepartmentDTO;
import com.edu.abc_it_solution.model.Depertment;
import com.edu.abc_it_solution.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Depertment>> createDepartment(@Valid @RequestBody DepartmentDTO departmentDTO) {
        Depertment createdDepartment = departmentService.createDepartment(departmentDTO);
        return new ResponseEntity<>(ApiResponse.success(createdDepartment, "Department created successfully"), HttpStatus.CREATED);
    }
}
