package com.edu.abc_it_solution.service.mapper;

import com.edu.abc_it_solution.dto.EmployeeDTO;
import com.edu.abc_it_solution.dto.EmployeeResDTO;
import com.edu.abc_it_solution.model.Depertment;
import com.edu.abc_it_solution.model.Employee;

public class EmployeeMapper {
    public static com.edu.abc_it_solution.dto.EmployeeDTO toDTO(Employee employee) {
        if (employee == null) {
            return null;
        }
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmployeeId(employee.getEmpId());
        dto.setEmployeeName(employee.getEmpName());
        dto.setEmail(employee.getEmail());
        dto.setCity(employee.getCity());
        if (employee.getDepartment() != null) {
            dto.setDepartmentId(employee.getDepartment().getDeptId());
        }
        dto.setSalary(employee.getSalary());
        return dto;
    }

    public static EmployeeResDTO toResDTO(Employee employee) {
        if (employee == null) {
            return null;
        }
        EmployeeResDTO dto = new EmployeeResDTO();
        dto.setEmployeeId(employee.getEmpId());
        dto.setEmployeeName(employee.getEmpName());
        dto.setEmail(employee.getEmail());
        dto.setCity(employee.getCity());
        if (employee.getDepartment() != null) {
            dto.setDepartmentName(employee.getDepartment().getDeptName());
        }
        dto.setSalary(employee.getSalary());
        return dto;
    }

    public static Employee toEntity(EmployeeDTO dto) {
        if (dto == null) {
            return null;
        }
        Employee employee = new Employee();
        employee.setEmpId(dto.getEmployeeId());
        employee.setEmpName(dto.getEmployeeName());
        employee.setEmail(dto.getEmail());
        employee.setCity(dto.getCity());
        if (dto.getDepartmentId() != null) {
            Depertment dept = new Depertment();
            dept.setDeptId(dto.getDepartmentId());
            employee.setDepartment(dept);
        }
        employee.setSalary(dto.getSalary());
        return employee;
    }
}
