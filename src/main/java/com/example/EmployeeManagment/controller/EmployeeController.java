package com.example.EmployeeManagment.controller;


import com.example.EmployeeManagment.dto.EmployeeRequest;
import com.example.EmployeeManagment.dto.EmployeeResponse;
import com.example.EmployeeManagment.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @Operation(summary = "Create Employee")
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(
            @Valid @RequestBody EmployeeRequest request) {

        EmployeeResponse response =
                service.saveEmployee(request);

        return new ResponseEntity<>(response,
                HttpStatus.CREATED);

    }

    @Operation(summary = "Get Employee By Id")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployee(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getEmployeeById(id));

    }

    @Operation(summary = "Get All Employees")
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>>
    getAllEmployees() {

        return ResponseEntity.ok(
                service.getAllEmployees());

    }

    @Operation(summary = "Update Employee")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse>
    updateEmployee(

            @PathVariable Long id,

            @Valid
            @RequestBody EmployeeRequest request) {

        return ResponseEntity.ok(
                service.updateEmployee(id, request));

    }

    @Operation(summary = "Delete Employee")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        service.deleteEmployee(id);

        return ResponseEntity.noContent().build();

    }

}