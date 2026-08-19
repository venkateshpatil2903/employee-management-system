package com.example.employee_management.mapper;

import com.example.employee_management.dto.EmployeeRequestDTO;
import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.entity.Employee;

import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    // DTO → Entity
    public Employee toEntity(EmployeeRequestDTO request) {

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());

        return employee;
    }


    // Entity → Response DTO
    public EmployeeResponseDTO toResponse(Employee employee) {

        EmployeeResponseDTO response =
                new EmployeeResponseDTO();

        response.setId(employee.getId());
        response.setName(employee.getName());
        response.setEmail(employee.getEmail());
        response.setSalary(employee.getSalary());

        if (employee.getDepartment() != null) {

            response.setDepartment(
                    employee.getDepartment().getName()
            );
        }

        return response;
    }
}