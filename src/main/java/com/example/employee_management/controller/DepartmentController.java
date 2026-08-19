package com.example.employee_management.controller;

import com.example.employee_management.entity.Department;
import com.example.employee_management.service.DepartmentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public DepartmentController(
            DepartmentService departmentService) {

        this.departmentService = departmentService;
    }


    // ==========================================
    // GET ALL
    // ==========================================

    @GetMapping
    public List<Department> getAllDepartments() {

        return departmentService
                .getAllDepartments();
    }


    // ==========================================
    // GET BY ID
    // ==========================================

    @GetMapping("/{id}")
    public ResponseEntity<Department>
    getDepartmentById(
            @PathVariable Long id) {

        Department department =
                departmentService
                        .getDepartmentById(id);

        return ResponseEntity.ok(
                department
        );
    }


    // ==========================================
    // CREATE
    // ==========================================

    @PostMapping
    public ResponseEntity<Department>
    createDepartment(
            @RequestBody Department department) {

        Department savedDepartment =
                departmentService
                        .createDepartment(
                                department
                        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedDepartment);
    }


    // ==========================================
    // UPDATE
    // ==========================================

    @PutMapping("/{id}")
    public ResponseEntity<Department>
    updateDepartment(
            @PathVariable Long id,
            @RequestBody Department department) {

        Department updatedDepartment =
                departmentService
                        .updateDepartment(
                                id,
                                department
                        );

        return ResponseEntity.ok(
                updatedDepartment
        );
    }


    // ==========================================
    // DELETE
    // ==========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteDepartment(
            @PathVariable Long id) {

        departmentService
                .deleteDepartment(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}