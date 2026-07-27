package com.example.EmployeeManagment.service;


import com.example.EmployeeManagment.dto.EmployeeRequest;
import com.example.EmployeeManagment.dto.EmployeeResponse;
import com.example.EmployeeManagment.entity.Employee;
import com.example.EmployeeManagment.exception.EmployeeNotFoundException;
import com.example.EmployeeManagment.mapper.EmployeeMapper;
import com.example.EmployeeManagment.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    private final EmployeeMapper mapper;

    @Override
    public EmployeeResponse saveEmployee(EmployeeRequest request) {

        log.info("Creating Employee with email : {}",
                request.getEmail());

        if (repository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Employee already exists with email : "
                            + request.getEmail());
        }

        Employee employee = mapper.toEntity(request);

        Employee savedEmployee = repository.save(employee);

        log.info("Employee Created Successfully. Id : {}",
                savedEmployee.getId());

        return mapper.toResponse(savedEmployee);

    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {

        log.info("Fetching Employee Id : {}", id);

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(id));

        return mapper.toResponse(employee);

    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {

        log.info("Fetching All Employees");

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    public EmployeeResponse updateEmployee(Long id,
                                           EmployeeRequest request) {

        log.info("Updating Employee Id : {}", id);

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(id));

        mapper.updateEmployee(request, employee);

        Employee updatedEmployee =
                repository.save(employee);

        log.info("Employee Updated Successfully");

        return mapper.toResponse(updatedEmployee);

    }

    @Override
    public void deleteEmployee(Long id) {

        log.info("Deleting Employee Id : {}", id);

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(id));

        repository.delete(employee);

        log.info("Employee Deleted Successfully");

    }

}