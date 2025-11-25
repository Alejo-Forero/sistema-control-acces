package com.uptc.access.domain.exception;

public class EmployeeAlreadyInsideException extends RuntimeException {
    public EmployeeAlreadyInsideException(String employeeId) {
        super("El empleado con documento " + employeeId + " ya se encuentra dentro de las instalaciones");
    }
}