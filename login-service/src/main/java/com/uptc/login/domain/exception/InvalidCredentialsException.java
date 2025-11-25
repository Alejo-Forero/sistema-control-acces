package com.uptc.login.domain.exception;

import com.uptc.common.exception.BusinessException;

public class InvalidCredentialsException extends BusinessException {
    public InvalidCredentialsException() {
        super("Invalid credentials provided", "INVALID_CREDENTIALS");
    }
}