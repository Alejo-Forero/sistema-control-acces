package com.uptc.login.application.usecase;

import com.uptc.common.event.EventType;
import com.uptc.login.application.service.JwtService;
import com.uptc.login.domain.exception.InvalidCredentialsException;
import com.uptc.login.domain.exception.UserLockedException;
import com.uptc.login.domain.exception.UserNotFoundException;
import com.uptc.login.domain.model.User;
import com.uptc.login.domain.port.in.AuthenticateUserUseCase;
import com.uptc.login.domain.port.out.EventPublisher;
import com.uptc.login.domain.port.out.PasswordEncoder;
import com.uptc.login.domain.port.out.UserRepository;
import com.uptc.login.infrastructure.event.UserAuthenticatedEvent;
import com.uptc.login.infrastructure.event.AuthenticationFailedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticateUserUseCaseImpl implements AuthenticateUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EventPublisher eventPublisher;
    private final JwtService jwtService;

    @Override
    @Transactional
    public String authenticate(Long userId, String password) {
        log.info("Authentication attempt for user ID: {}", userId);

        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> {
                    log.warn("User not found: {}", userId);
                    publishUserNotFoundEvent(userId);
                    return new UserNotFoundException(userId);
                });

        if (user.isLocked()) {
            log.warn("User is locked: {}", userId);
            publishUserLockedEvent(userId);
            throw new UserLockedException();
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            log.warn("Invalid credentials for user: {}", userId);
            user.incrementFailedAttempts();
            userRepository.save(user);

            if (user.getFailedAttempts() >= 3) {
                publishAttemptsExceededEvent(userId);
            }

            publishAuthenticationFailedEvent(userId);
            throw new InvalidCredentialsException();
        }

        user.resetFailedAttempts();
        userRepository.save(user);

        String token = jwtService.generateToken(userId.toString());

        publishUserAuthenticatedEvent(userId);
        log.info("User authenticated successfully: {}", userId);

        return token;
    }

    private void publishUserAuthenticatedEvent(Long userId) {
        UserAuthenticatedEvent event = new UserAuthenticatedEvent();
        event.setUserId(userId);
        eventPublisher.publish(event);
    }

    private void publishAuthenticationFailedEvent(Long userId) {
        AuthenticationFailedEvent event = new AuthenticationFailedEvent();
        event.setUserId(userId);
        event.setReason("Invalid credentials");
        eventPublisher.publish(event);
    }

    private void publishUserNotFoundEvent(Long userId) {
        AuthenticationFailedEvent event = new AuthenticationFailedEvent();
        event.setUserId(userId);
        event.setReason("User not found");
        event.setAlertCode("LOGIN_USR_NOT_REGISTERED");
        eventPublisher.publish(event);
    }

    private void publishAttemptsExceededEvent(Long userId) {
        AuthenticationFailedEvent event = new AuthenticationFailedEvent();
        event.setUserId(userId);
        event.setReason("Login attempts exceeded");
        event.setAlertCode("LOGIN_USR_ATTEMPS_EXCEEDED");
        eventPublisher.publish(event);
    }

    private void publishUserLockedEvent(Long userId) {
        AuthenticationFailedEvent event = new AuthenticationFailedEvent();
        event.setUserId(userId);
        event.setReason("User account locked");
        eventPublisher.publish(event);
    }
}