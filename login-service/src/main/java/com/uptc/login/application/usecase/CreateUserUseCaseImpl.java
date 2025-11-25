package com.uptc.login.application.usecase;

import com.uptc.login.domain.exception.DuplicateUserException;
import com.uptc.login.domain.model.User;
import com.uptc.login.domain.port.in.CreateUserUseCase;
import com.uptc.login.domain.port.out.PasswordEncoder;
import com.uptc.login.domain.port.out.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateUserUseCaseImpl implements CreateUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User createUser(Long userId, String password) {
        log.info("Creating user with ID: {}", userId);

        if (userRepository.existsByUserId(userId)) {
            throw new DuplicateUserException(userId);
        }

        User user = User.builder()
                .userId(userId)
                .password(passwordEncoder.encode(password))
                .locked(false)
                .failedAttempts(0)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);
        log.info("User created successfully with ID: {}", userId);

        return savedUser;
    }
}