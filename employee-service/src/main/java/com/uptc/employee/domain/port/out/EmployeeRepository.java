package com.uptc.employee.domain.port.out;

import com.uptc.employee.domain.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {
    Employee save(Employee employee);
    Optional<Employee> findByDocument(String document);
    List<Employee> findAll();
    boolean existsByDocument(String document);
    void delete(String document);
}