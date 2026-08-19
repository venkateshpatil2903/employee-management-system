package com.example.employee_management.exception;

public class DepartmentAlreadyExistsException
        extends RuntimeException {

    public DepartmentAlreadyExistsException(
            String name) {

        super(
                "Department '"
                        + name
                        + "' already exists"
        );
    }
}