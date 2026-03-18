package com.web.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "EMPLOYEES")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long empId;

    @Column(name = "NAME", nullable = false)
    private String empName;

    @Column(name = "DEPARTMENT")
    private String dept;

    @Column(name = "SALARY")
    private Double salary;

    @Column(name = "HIRE_DATE")
    private LocalDate hireDate;

}
