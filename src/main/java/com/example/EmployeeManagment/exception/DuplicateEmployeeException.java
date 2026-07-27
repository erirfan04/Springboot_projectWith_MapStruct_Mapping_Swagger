package com.example.EmployeeManagment.exception;

public class DuplicateEmployeeException extends RuntimeException {

    public DuplicateEmployeeException(String email) {
        super("Employee already exists with email : " + email);
    }

}