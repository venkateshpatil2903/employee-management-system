package com.example.employee_management.service;

import com.example.employee_management.dto.EmployeeRequestDTO;
import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.entity.Department;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.exception.EmployeeNotFoundException;
import com.example.employee_management.mapper.EmployeeMapper;
import com.example.employee_management.repository.DepartmentRepository;
import com.example.employee_management.repository.EmployeeRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final DepartmentRepository departmentRepository;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public EmployeeService(
            EmployeeRepository employeeRepository,
            EmployeeMapper employeeMapper,
            DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
        this.departmentRepository = departmentRepository;
    }


    // =====================================================
    // GET ALL EMPLOYEES
    // =====================================================

    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees =
                employeeRepository.findAll();

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // GET EMPLOYEE BY ID
    // =====================================================

    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee =
                employeeRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new EmployeeNotFoundException(id)
                        );

        return employeeMapper.toResponse(employee);
    }


    // =====================================================
    // CREATE EMPLOYEE
    // =====================================================

    public EmployeeResponseDTO createEmployee(
            EmployeeRequestDTO request) {

        // Find department using the department name
        Department department =
                departmentRepository
                        .findByNameIgnoreCase(
                                request.getDepartment()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department '"
                                                + request.getDepartment()
                                                + "' not found"
                                )
                        );

        // Convert DTO to Employee entity
        Employee employee =
                employeeMapper.toEntity(request);

        // Connect Employee with Department
        employee.setDepartment(department);

        // Save employee
        Employee savedEmployee =
                employeeRepository.save(employee);

        // Convert entity to response DTO
        return employeeMapper.toResponse(savedEmployee);
    }


    // =====================================================
    // UPDATE EMPLOYEE
    // =====================================================

    public EmployeeResponseDTO updateEmployee(
            Long id,
            EmployeeRequestDTO request) {

        // Find existing employee
        Employee existingEmployee =
                employeeRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new EmployeeNotFoundException(id)
                        );

        // Find new department
        Department department =
                departmentRepository
                        .findByNameIgnoreCase(
                                request.getDepartment()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department '"
                                                + request.getDepartment()
                                                + "' not found"
                                )
                        );

        // Update employee fields
        existingEmployee.setName(
                request.getName()
        );

        existingEmployee.setEmail(
                request.getEmail()
        );

        existingEmployee.setSalary(
                request.getSalary()
        );

        // Update department relationship
        existingEmployee.setDepartment(
                department
        );

        // Save updated employee
        Employee updatedEmployee =
                employeeRepository.save(
                        existingEmployee
                );

        // Return response DTO
        return employeeMapper.toResponse(
                updatedEmployee
        );
    }


    // =====================================================
    // DELETE EMPLOYEE
    // =====================================================

    public void deleteEmployee(Long id) {

        // Check whether employee exists
        employeeRepository
                .findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(id)
                );

        // Delete employee
        employeeRepository.deleteById(id);
    }


    // =====================================================
    // SEARCH BY NAME
    // =====================================================

    public List<EmployeeResponseDTO> searchEmployeesByName(
            String name) {

        List<Employee> employees =
                employeeRepository
                        .findByNameContainingIgnoreCase(
                                name
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // FIND BY DEPARTMENT
    // =====================================================

    public List<EmployeeResponseDTO> getEmployeesByDepartment(
            String department) {

        List<Employee> employees =
                employeeRepository
                        .findByDepartment_NameIgnoreCase(
                                department
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // SALARY GREATER THAN
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryGreaterThan(
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findBySalaryGreaterThan(
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // SALARY GREATER THAN OR EQUAL
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryGreaterThanEqual(
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findBySalaryGreaterThanEqual(
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // SALARY LESS THAN
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryLessThan(
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findBySalaryLessThan(
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // SALARY LESS THAN OR EQUAL
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesWithSalaryLessThanEqual(
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findBySalaryLessThanEqual(
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // SALARY BETWEEN
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesBySalaryRange(
            double minSalary,
            double maxSalary) {

        List<Employee> employees =
                employeeRepository
                        .findBySalaryBetween(
                                minSalary,
                                maxSalary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // DEPARTMENT AND SALARY
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentAndSalary(
            String department,
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findByDepartment_NameIgnoreCaseAndSalaryGreaterThan(
                                department,
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // DEPARTMENT OR SALARY
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentOrSalary(
            String department,
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findByDepartment_NameIgnoreCaseOrSalaryGreaterThan(
                                department,
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // DEPARTMENT + SALARY ASCENDING
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentSalaryAsc(
            String department) {

        List<Employee> employees =
                employeeRepository
                        .findByDepartment_NameIgnoreCaseOrderBySalaryAsc(
                                department
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // DEPARTMENT + SALARY DESCENDING
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentSalaryDesc(
            String department) {

        List<Employee> employees =
                employeeRepository
                        .findByDepartment_NameIgnoreCaseOrderBySalaryDesc(
                                department
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // JPQL CUSTOM QUERY
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesByDepartmentAndMinimumSalary(
            String department,
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findEmployeesByDepartmentAndMinimumSalary(
                                department,
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // NATIVE SQL QUERY
    // =====================================================

    public List<EmployeeResponseDTO>
    getEmployeesUsingNativeQuery(
            double salary) {

        List<Employee> employees =
                employeeRepository
                        .findEmployeesWithSalaryGreaterThan(
                                salary
                        );

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }


    // =====================================================
    // PAGINATION + SORTING
    // =====================================================

    public Page<EmployeeResponseDTO> getEmployees(
            Pageable pageable) {

        Page<Employee> employeePage =
                employeeRepository.findAll(
                        pageable
                );

        return employeePage.map(
                employeeMapper::toResponse
        );
    }
}