package com.uptc.access.infrastructure.adapter.out.client;

import com.uptc.access.domain.port.out.EmployeeValidationPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmployeeValidationAdapter implements EmployeeValidationPort {

    private final EmployeeServiceClient employeeServiceClient;

    @Override
    public boolean employeeExists(String employeeId) {
        try {
            log.debug("Checking if employee exists: {}", employeeId);
            Optional<EmployeeDto> employee = findEmployee(employeeId);
            boolean exists = employee.isPresent();
            log.debug("Employee {} exists: {}", employeeId, exists);
            return exists;
        } catch (Exception e) {
            log.error("Error checking if employee exists: {}", employeeId, e);
            return false;
        }
    }

    @Override
    public boolean isEmployeeActive(String employeeId) {
        try {
            log.debug("Checking if employee is active: {}", employeeId);
            Optional<EmployeeDto> employee = findEmployee(employeeId);
            boolean isActive = employee.map(EmployeeDto::getStatus).orElse(false);
            log.debug("Employee {} is active: {}", employeeId, isActive);
            return isActive;
        } catch (Exception e) {
            log.error("Error checking if employee is active: {}", employeeId, e);
            return false;
        }
    }

    private Optional<EmployeeDto> findEmployee(String employeeId) {
        try {
            EmployeeListResponse response = employeeServiceClient.findAllEmployees();

            if (response == null || response.getData() == null) {
                log.warn("Employee service returned null or empty response");
                return Optional.empty();
            }

            return response.getData().stream()
                    .filter(emp -> employeeId.equals(emp.getDocument()))
                    .findFirst();

        } catch (Exception e) {
            log.error("Error fetching employee data from service", e);
            throw e;
        }
    }
}