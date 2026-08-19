package com.example.employee_management.repository;

import com.example.employee_management.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long>,
        JpaSpecificationExecutor<Employee> {

    // =========================
    // BASIC SEARCH
    // =========================

    List<Employee> findByDepartment_NameIgnoreCase(
            String department);

    List<Employee> findByNameContainingIgnoreCase(String name);

    List<Employee> findByEmail(String email);


    // =========================
    // SALARY SEARCH
    // =========================

    List<Employee> findBySalaryGreaterThan(double salary);

    List<Employee> findBySalaryGreaterThanEqual(double salary);

    List<Employee> findBySalaryLessThan(double salary);

    List<Employee> findBySalaryLessThanEqual(double salary);

    List<Employee> findBySalaryBetween(
            double minSalary,
            double maxSalary);


    // =========================
    // COMBINED CONDITIONS
    // =========================
    List<Employee>
    findByDepartment_NameIgnoreCaseAndSalaryGreaterThan(
            String department,
            double salary);

    List<Employee>
    findByDepartment_NameIgnoreCaseOrSalaryGreaterThan(
            String department,
            double salary);


    // =========================
    // SORTING
    // =========================

    List<Employee>
    findByDepartment_NameIgnoreCaseOrderBySalaryAsc(
            String department);

    List<Employee>
    findByDepartment_NameIgnoreCaseOrderBySalaryDesc(
            String department);

    // =========================
    // JPQL CUSTOM QUERY
    // =========================

    @Query("""
        SELECT e
        FROM Employee e
        WHERE e.department = :department
        AND e.salary > :salary
    """)
    List<Employee> findEmployeesByDepartmentAndMinimumSalary(
            @Param("department") String department,
            @Param("salary") double salary);


    // =========================
    // NATIVE SQL
    // =========================

    @Query(
            value = """
            SELECT *
            FROM employees
            WHERE salary > :salary
        """,
            nativeQuery = true
    )
    List<Employee> findEmployeesWithSalaryGreaterThan(
            @Param("salary") double salary);


    // =========================
    // PAGINATION
    // =========================

    Page<Employee> findAll(Pageable pageable);
}