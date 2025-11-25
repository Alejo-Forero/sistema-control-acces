package com.uptc.login.domain.port.in;

public interface AuthenticateUserUseCase {
    String authenticate(Long userId, String password);
}