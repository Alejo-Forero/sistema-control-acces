package com.uptc.employee.domain.exception;

import com.uptc.common.exception.BusinessException;

public class InvalidEmployeeDataException extends BusinessException {
    public InvalidEmployeeDataException(String message) {
        super(message, "INVALID_EMPLOYEE_DATA");
    }
}