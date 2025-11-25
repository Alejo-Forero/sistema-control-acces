package com.uptc.employee.application.usecase;

import com.uptc.employee.domain.model.Employee;
import com.uptc.employee.domain.port.in.FindAllEmployeesUseCase;
import com.uptc.employee.domain.port.out.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FindAllEmployeesUseCaseImpl implements FindAllEmployeesUseCase {

    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        log.info("Finding all employees");
        return employeeRepository.findAll();
    }
}