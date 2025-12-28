package com.edu.abc_it_solution.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edu.abc_it_solution.dto.EmployeeDTO;
import com.edu.abc_it_solution.dto.EmployeeResDTO;
import com.edu.abc_it_solution.exception.CustomValidationException;
import com.edu.abc_it_solution.model.Employee;
import com.edu.abc_it_solution.repository.DepertmentRepository;
import com.edu.abc_it_solution.repository.EmployeeRepository;
import com.edu.abc_it_solution.service.EmployeeService;
import com.edu.abc_it_solution.service.mapper.EmployeeMapper;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepertmentRepository depertmentRepository;


    @Override
    public void createEmployee(EmployeeDTO employeedata) {
        List<String> errors = new ArrayList<>();
        if (employeeRepository.existsByEmail(employeedata.getEmail())) {
            errors.add("Email already exists");
        }
        if (!depertmentRepository.existsById(employeedata.getDepartmentId())) {
            errors.add("Department does not exist");
        }

        if (!errors.isEmpty()) {
            throw new CustomValidationException("Validation failed", errors);
        }

        Employee employee = EmployeeMapper.toEntity(employeedata);
        employeeRepository.save(employee);

    }

    @Override
    public List<EmployeeResDTO> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResDTO> employeeDTOs = new ArrayList<>();
        for (Employee emp : employees) {
            employeeDTOs.add(EmployeeMapper.toResDTO(emp));
        }
        return employeeDTOs;
    }

    @Override
    public EmployeeResDTO getEmployeeById(Long empId) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new CustomValidationException("Employee not found", List.of("Employee with ID " + empId + " not found")));
        return EmployeeMapper.toResDTO(employee);
    }

    @Override
    public EmployeeDTO updateEmployee(Long empId, EmployeeDTO employee) {
        Employee existingEmployee = employeeRepository.findById(empId)
                .orElseThrow(() -> new CustomValidationException("Employee not found", List.of("Employee with ID " + empId + " not found")));
        existingEmployee.setEmpName(employee.getEmployeeName());
        if (!existingEmployee.getEmail().equals(employee.getEmail()) && employeeRepository.existsByEmail(employee.getEmail())) {
            throw new CustomValidationException("Email already exists", List.of("Email " + employee.getEmail() + " is already in use"));
        }
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setCity(employee.getCity());
        existingEmployee.setDepartment(depertmentRepository.findById(employee.getDepartmentId())
                .orElseThrow(() -> new CustomValidationException("Department not found", List.of("Department with ID " + employee.getDepartmentId() + " not found"))));
        existingEmployee.setSalary(employee.getSalary());
        employeeRepository.save(existingEmployee);
        return EmployeeMapper.toDTO(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long empId) {
        if (!employeeRepository.existsById(empId)) {
            throw new CustomValidationException("Employee not found", List.of("Employee with ID " + empId + " not found"));
        }
        employeeRepository.deleteById(empId);
    }
}
