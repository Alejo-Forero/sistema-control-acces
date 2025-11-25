package com.uptc.employee.domain.exception;

import com.uptc.common.exception.BusinessException;

public class DuplicateEmployeeException extends BusinessException {
    public DuplicateEmployeeException(String document) {
        super("Employee already exists with document: " + document, "DUPLICATE_EMPLOYEE");
    }
}