package com.web.demo.dtos;

import java.time.LocalDate;

public record EmployeeDto(
        Long empId,
        String empName,
        LocalDate dob,
        Double salary
) {}
