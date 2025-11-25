package com.uptc.login.domain.exception;

import com.uptc.common.exception.BusinessException;

public class UserNotFoundException extends BusinessException {
    public UserNotFoundException(Long userId) {
        super("User not found with ID: " + userId, "USER_NOT_FOUND");
    }
}