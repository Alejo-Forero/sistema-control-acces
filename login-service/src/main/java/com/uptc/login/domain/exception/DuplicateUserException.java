package com.uptc.login.domain.exception;

import com.uptc.common.exception.BusinessException;

public class DuplicateUserException extends BusinessException {
    public DuplicateUserException(Long userId) {
        super("User already exists with ID: " + userId, "DUPLICATE_USER");
    }
}