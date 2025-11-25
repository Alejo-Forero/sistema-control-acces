package com.uptc.login.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginAttempt {
    private Long userId;
    private LocalDateTime attemptTime;
    private boolean success;
    private String ipAddress;
}