package com.example.employee_management.service;

import com.example.employee_management.entity.Department;
import com.example.employee_management.exception.DepartmentAlreadyExistsException;
import com.example.employee_management.repository.DepartmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;


    public DepartmentService(
            DepartmentRepository departmentRepository) {

        this.departmentRepository =
                departmentRepository;
    }


    // ==========================================
    // GET ALL
    // ==========================================

    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();
    }


    // ==========================================
    // GET BY ID
    // ==========================================

    public Department getDepartmentById(Long id) {

        return departmentRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Department with ID "
                                        + id
                                        + " not found"
                        )
                );
    }


    // ==========================================
    // CREATE
    // ==========================================

    public Department createDepartment(
            Department department) {

        departmentRepository
                .findByNameIgnoreCase(
                        department.getName()
                )
                .ifPresent(existingDepartment -> {

                    throw new DepartmentAlreadyExistsException(
                            department.getName()
                    );

                });

        return departmentRepository.save(
                department
        );
    }


    // ==========================================
    // UPDATE
    // ==========================================

    public Department updateDepartment(
            Long id,
            Department department) {

        Department existingDepartment =
                departmentRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department with ID "
                                                + id
                                                + " not found"
                                )
                        );

        existingDepartment.setName(
                department.getName()
        );

        return departmentRepository.save(
                existingDepartment
        );
    }


    // ==========================================
    // DELETE
    // ==========================================

    public void deleteDepartment(Long id) {

        Department department =
                departmentRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department with ID "
                                                + id
                                                + " not found"
                                )
                        );

        departmentRepository.delete(
                department
        );
    }
}