package com.example.EmployeeManagment.mapper;

import com.example.EmployeeManagment.dto.AddressRequest;
import com.example.EmployeeManagment.dto.AddressResponse;
import com.example.EmployeeManagment.dto.EmployeeRequest;
import com.example.EmployeeManagment.dto.EmployeeResponse;
import com.example.EmployeeManagment.entity.Address;
import com.example.EmployeeManagment.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EmployeeMapper {

    Employee toEntity(EmployeeRequest request);

    EmployeeResponse toResponse(Employee employee);

    Address toAddress(AddressRequest request);

    AddressResponse toAddressResponse(Address address);

    // ⭐ Add this method
    void updateEmployee(EmployeeRequest request,
                        @MappingTarget Employee employee);

}