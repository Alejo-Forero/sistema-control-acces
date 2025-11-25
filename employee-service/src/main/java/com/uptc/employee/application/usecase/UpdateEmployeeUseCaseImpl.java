package com.uptc.employee.application.usecase;

import com.uptc.employee.domain.exception.EmployeeNotFoundException;
import com.uptc.employee.domain.model.*;
import com.uptc.employee.domain.port.in.UpdateEmployeeUseCase;
import com.uptc.employee.domain.port.out.EmployeeRepository;
import com.uptc.employee.domain.port.out.EventPublisher;
import com.uptc.employee.infrastructure.event.EmployeeUpdatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdateEmployeeUseCaseImpl implements UpdateEmployeeUseCase {

    private final EmployeeRepository employeeRepository;
    private final EventPublisher eventPublisher;

    @Override
    @Transactional
    public Employee updateEmployee(String document, String firstname, String lastname,
                                   String email, String phone, boolean status) {
        log.info("Updating employee with document: {}", document);

        Employee employee = employeeRepository.findByDocument(document)
                .orElseThrow(() -> new EmployeeNotFoundException(document));

        employee.setFirstname(firstname);
        employee.setLastname(lastname);
        employee.setEmail(new Email(email));
        employee.setPhone(new PhoneNumber(phone));
        employee.setStatus(status);
        employee.setUpdatedAt(LocalDateTime.now());

        Employee updatedEmployee = employeeRepository.save(employee);
        EmployeeUpdatedEvent event = new EmployeeUpdatedEvent();
        event.setDocument(document);
        event.setFirstname(firstname);
        event.setLastname(lastname);
        event.setEmail(email);
        event.setPhone(phone);
        event.setStatus(status);
        eventPublisher.publish(event);

        log.info("Employee updated successfully with document: {}", document);
        return updatedEmployee;
    }
}