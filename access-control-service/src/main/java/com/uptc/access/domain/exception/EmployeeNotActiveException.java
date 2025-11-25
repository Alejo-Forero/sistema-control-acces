package com.uptc.access.domain.exception;

public class EmployeeNotActiveException extends RuntimeException {
    public EmployeeNotActiveException(String employeeId) {
        super("El empleado con documento " + employeeId + " no está activo");
    }
}