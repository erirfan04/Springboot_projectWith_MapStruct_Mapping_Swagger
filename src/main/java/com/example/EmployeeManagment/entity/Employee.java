package com.example.EmployeeManagment.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="employees")
public class Employee{

    @Id

    @GeneratedValue

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private Double salary;

    @OneToOne(cascade=CascadeType.ALL)

    @JoinColumn(name="address_id")

    private Address address;

}