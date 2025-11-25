package com.uptc.access.domain.exception;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String employeeId) {
        super("Empleado no encontrado con documento: " + employeeId);
    }
}