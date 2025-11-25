package com.uptc.login.domain.port.in;

import com.uptc.login.domain.model.User;

public interface CreateUserUseCase {
    User createUser(Long userId, String password);
}