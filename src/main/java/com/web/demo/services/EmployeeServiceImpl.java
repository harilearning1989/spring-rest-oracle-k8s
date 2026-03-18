package com.web.demo.services;

import com.web.demo.dtos.EmployeeDto;
import com.web.demo.mappers.EmployeeMapper;
import com.web.demo.models.Employee;
import com.web.demo.repos.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public EmployeeDto saveEmployee(EmployeeDto dto) {
        Employee emp = EmployeeMapper.toEntity(dto);
        return EmployeeMapper.toDto(repository.save(emp));
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        return repository.findAll()
                .stream()
                .map(EmployeeMapper::toDto)
                .toList();
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee emp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return EmployeeMapper.toDto(emp);
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto dto) {
        Employee existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setEmpName(dto.empName());
        existing.setHireDate(dto.hireDate());
        existing.setSalary(dto.salary());

        return EmployeeMapper.toDto(repository.save(existing));
    }

    @Override
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}
