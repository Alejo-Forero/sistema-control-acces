package com.uptc.access.domain.exception;

public class EmployeeAlreadyLeftException extends RuntimeException {
    public EmployeeAlreadyLeftException(String employeeId) {
        super("El empleado con documento " + employeeId + " ya registró su salida");
    }
}