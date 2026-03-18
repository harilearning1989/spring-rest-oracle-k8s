package com.web.demo.mappers;


import com.web.demo.dtos.EmployeeDto;
import com.web.demo.models.Employee;

public class EmployeeMapper {

    public static EmployeeDto toDto(Employee emp) {
        return new EmployeeDto(
                emp.getEmpId(),
                emp.getEmpName(),
                emp.getHireDate(),
                emp.getSalary()
        );
    }

    public static Employee toEntity(EmployeeDto dto) {
        Employee emp = new Employee();
        emp.setEmpId(dto.empId());
        emp.setEmpName(dto.empName());
        emp.setHireDate(dto.hireDate());
        emp.setSalary(dto.salary());
        return emp;
    }
}
