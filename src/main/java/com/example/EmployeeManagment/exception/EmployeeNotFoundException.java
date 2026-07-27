package com.example.EmployeeManagment.exception;

public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(Long id) {
        super("Employee not found with Id : " + id);
    }

}