package com.uptc.login.domain.exception;

import com.uptc.common.exception.BusinessException;

public class UserLockedException extends BusinessException {
    public UserLockedException() {
        super("User account is locked due to multiple failed login attempts", "USER_LOCKED");
    }
}