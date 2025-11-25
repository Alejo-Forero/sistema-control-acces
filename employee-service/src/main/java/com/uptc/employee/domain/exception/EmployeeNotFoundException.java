package com.uptc.employee.domain.exception;

import com.uptc.common.exception.BusinessException;

public class EmployeeNotFoundException extends BusinessException {
    public EmployeeNotFoundException(String document) {
        super("Employee not found with document: " + document, "EMPLOYEE_NOT_FOUND");
    }
}