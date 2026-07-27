package com.example.EmployeeManagment.service;



import com.example.EmployeeManagment.dto.EmployeeRequest;
import com.example.EmployeeManagment.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse saveEmployee(EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long id);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse updateEmployee(Long id,
                                    EmployeeRequest request);

    void deleteEmployee(Long id);

}