package com.uptc.employee.application.usecase;

import com.uptc.employee.domain.exception.DuplicateEmployeeException;
import com.uptc.employee.domain.model.*;
import com.uptc.employee.domain.port.in.CreateEmployeeUseCase;
import com.uptc.employee.domain.port.out.EmployeeRepository;
import com.uptc.employee.domain.port.out.EventPublisher;
import com.uptc.employee.infrastructure.event.EmployeeCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateEmployeeUseCaseImpl implements CreateEmployeeUseCase {

    private final EmployeeRepository employeeRepository;
    private final EventPublisher eventPublisher;

    @Override
    @Transactional
    public Employee createEmployee(String document, String firstname, String lastname,
                                   String email, String phone, boolean status) {
        log.info("Creating employee with document: {}", document);

        if (employeeRepository.existsByDocument(document)) {
            throw new DuplicateEmployeeException(document);
        }

        Employee employee = Employee.builder()
                .document(new Document(document))
                .firstname(firstname)
                .lastname(lastname)
                .email(new Email(email))
                .phone(new PhoneNumber(phone))
                .status(status)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Employee savedEmployee = employeeRepository.save(employee);

        EmployeeCreatedEvent event = new EmployeeCreatedEvent();
        event.setDocument(document);
        event.setFirstname(firstname);
        event.setLastname(lastname);
        event.setEmail(email);
        event.setPhone(phone);
        event.setStatus(status);
        eventPublisher.publish(event);

        log.info("Employee created successfully with document: {}", document);
        return savedEmployee;
    }
}