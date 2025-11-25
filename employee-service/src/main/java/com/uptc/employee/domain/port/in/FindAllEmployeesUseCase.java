package com.uptc.employee.domain.port.in;

import com.uptc.employee.domain.model.Employee;

import java.util.List;

public interface FindAllEmployeesUseCase {
    List<Employee> findAll();
}