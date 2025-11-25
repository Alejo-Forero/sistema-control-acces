package com.uptc.login.domain.port.out;

import com.uptc.login.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}