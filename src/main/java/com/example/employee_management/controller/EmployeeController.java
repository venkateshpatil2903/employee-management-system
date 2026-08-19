package com.example.employee_management.controller;

import com.example.employee_management.dto.EmployeeRequestDTO;
import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public EmployeeController(
            EmployeeService employeeService) {

        this.employeeService = employeeService;
    }


    // =====================================================
    // GET ALL EMPLOYEES
    // =====================================================

    @GetMapping
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeService.getAllEmployees();
    }


    // =====================================================
    // GET EMPLOYEE BY ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        EmployeeResponseDTO response =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(response);
    }


    // =====================================================
    // CREATE EMPLOYEE
    // =====================================================

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {

        EmployeeResponseDTO response =
                employeeService.createEmployee(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // =====================================================
    // UPDATE EMPLOYEE
    // =====================================================

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {

        EmployeeResponseDTO response =
                employeeService.updateEmployee(
                        id,
                        request
                );

        return ResponseEntity.ok(response);
    }


    // =====================================================
    // DELETE EMPLOYEE
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity
                .noContent()
                .build();
    }


    // =====================================================
    // SEARCH BY NAME
    // =====================================================

    @GetMapping("/search")
    public List<EmployeeResponseDTO> searchEmployees(
            @RequestParam String name) {

        return employeeService
                .searchEmployeesByName(name);
    }


    // =====================================================
    // FIND BY DEPARTMENT
    // =====================================================

    @GetMapping("/department/{department}")
    public List<EmployeeResponseDTO> getEmployeesByDepartment(
            @PathVariable String department) {

        return employeeService
                .getEmployeesByDepartment(department);
    }


    // =====================================================
    // SALARY GREATER THAN
    // =====================================================

    @GetMapping("/salary/greater-than/{salary}")
    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryGreaterThan(
            @PathVariable double salary) {

        return employeeService
                .getEmployeesWithSalaryGreaterThan(salary);
    }


    // =====================================================
    // SALARY GREATER THAN OR EQUAL
    // =====================================================

    @GetMapping("/salary/greater-than-equal/{salary}")
    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryGreaterThanEqual(
            @PathVariable double salary) {

        return employeeService
                .getEmployeesWithSalaryGreaterThanEqual(
                        salary
                );
    }


    // =====================================================
    // SALARY LESS THAN
    // =====================================================

    @GetMapping("/salary/less-than/{salary}")
    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryLessThan(
            @PathVariable double salary) {

        return employeeService
                .getEmployeesWithSalaryLessThan(
                        salary
                );
    }


    // =====================================================
    // SALARY LESS THAN OR EQUAL
    // =====================================================

    @GetMapping("/salary/less-than-equal/{salary}")
    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryLessThanEqual(
            @PathVariable double salary) {

        return employeeService
                .getEmployeesWithSalaryLessThanEqual(
                        salary
                );
    }


    // =====================================================
    // SALARY RANGE
    // =====================================================

    @GetMapping("/salary/range")
    public List<EmployeeResponseDTO>
    getEmployeesBySalaryRange(
            @RequestParam double min,
            @RequestParam double max) {

        return employeeService
                .getEmployeesBySalaryRange(
                        min,
                        max
                );
    }


    // =====================================================
    // DEPARTMENT AND SALARY
    // =====================================================

    @GetMapping("/filter/department-salary")
    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentAndSalary(
            @RequestParam String department,
            @RequestParam double salary) {

        return employeeService
                .getEmployeesByDepartmentAndSalary(
                        department,
                        salary
                );
    }


    // =====================================================
    // DEPARTMENT OR SALARY
    // =====================================================

    @GetMapping("/filter/department-or-salary")
    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentOrSalary(
            @RequestParam String department,
            @RequestParam double salary) {

        return employeeService
                .getEmployeesByDepartmentOrSalary(
                        department,
                        salary
                );
    }


    // =====================================================
    // DEPARTMENT + SALARY ASCENDING
    // =====================================================

    @GetMapping("/sort/department/salary-asc/{department}")
    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentSalaryAsc(
            @PathVariable String department) {

        return employeeService
                .getEmployeesByDepartmentSalaryAsc(
                        department
                );
    }


    // =====================================================
    // DEPARTMENT + SALARY DESCENDING
    // =====================================================

    @GetMapping("/sort/department/salary-desc/{department}")
    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentSalaryDesc(
            @PathVariable String department) {

        return employeeService
                .getEmployeesByDepartmentSalaryDesc(
                        department
                );
    }


    // =====================================================
    // JPQL CUSTOM QUERY
    // =====================================================

    @GetMapping("/advanced-filter")
    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentAndMinimumSalary(
            @RequestParam String department,
            @RequestParam double salary) {

        return employeeService
                .getEmployeesByDepartmentAndMinimumSalary(
                        department,
                        salary
                );
    }


    // =====================================================
    // NATIVE SQL QUERY
    // =====================================================

    @GetMapping("/native/high-salary/{salary}")
    public List<EmployeeResponseDTO>
    getEmployeesUsingNativeQuery(
            @PathVariable double salary) {

        return employeeService
                .getEmployeesUsingNativeQuery(
                        salary
                );
    }


    // =====================================================
    // PAGINATION + SORTING
    // =====================================================

    @GetMapping("/page")
    public Page<EmployeeResponseDTO> getEmployees(
            @PageableDefault(size = 10)
            Pageable pageable) {

        return employeeService
                .getEmployees(pageable);
    }
}