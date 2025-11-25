package com.uptc.access.domain.port.out;

public interface EmployeeValidationPort {
    boolean isEmployeeActive(String employeeId);
    boolean employeeExists(String employeeId);
}