package com.uptc.employee.application.usecase;

import com.uptc.employee.domain.exception.EmployeeNotFoundException;
import com.uptc.employee.domain.model.Employee;
import com.uptc.employee.domain.port.in.DeactivateEmployeeUseCase;
import com.uptc.employee.domain.port.out.EmployeeRepository;
import com.uptc.employee.domain.port.out.EventPublisher;
import com.uptc.employee.infrastructure.event.EmployeeDeactivatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeactivateEmployeeUseCaseImpl implements DeactivateEmployeeUseCase {

    private final EmployeeRepository employeeRepository;
    private final EventPublisher eventPublisher;

    @Override
    @Transactional
    public Employee deactivateEmployee(String document) {
        log.info("Deactivating employee with document: {}", document);

        Employee employee = employeeRepository.findByDocument(document)
                .orElseThrow(() -> new EmployeeNotFoundException(document));

        employee.deactivate();
        employee.setUpdatedAt(LocalDateTime.now());

        Employee deactivatedEmployee = employeeRepository.save(employee);

        EmployeeDeactivatedEvent event = new EmployeeDeactivatedEvent();
        event.setDocument(document);
        eventPublisher.publish(event);

        log.info("Employee deactivated successfully with document: {}", document);
        return deactivatedEmployee;
    }
}