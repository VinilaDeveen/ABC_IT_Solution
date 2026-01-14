package com.edu.abc_it_solution.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edu.abc_it_solution.dto.DepartmentDTO;
import com.edu.abc_it_solution.exception.CustomValidationException;
import com.edu.abc_it_solution.model.Depertment;
import com.edu.abc_it_solution.repository.DepertmentRepository;
import com.edu.abc_it_solution.service.DepartmentService;

import java.util.Collections;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepertmentRepository departmentRepository;

    @Override
    public Depertment createDepartment(DepartmentDTO departmentDTO) {
        if (departmentDTO.getDeptName() == null || departmentDTO.getDeptName().trim().isEmpty()) {
             throw new CustomValidationException("Validation Error", Collections.singletonList("Department name cannot be empty"));
        }
        
        if (departmentRepository.existsByDeptName(departmentDTO.getDeptName())) {
             throw new CustomValidationException("Validation Error", Collections.singletonList("Department already exists"));
        }

        Depertment department = new Depertment();
        department.setDeptName(departmentDTO.getDeptName());
        
        return departmentRepository.save(department);
    }
}
