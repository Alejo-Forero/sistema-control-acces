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
public class User {
    private Long id;
    private Long userId;
    private String password;
    private boolean locked;
    private LocalDateTime lockExpiration;
    private int failedAttempts;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public boolean isLocked() {
        if (!locked) {
            return false;
        }

        if (lockExpiration != null && LocalDateTime.now().isAfter(lockExpiration)) {
            unlock();
            return false;
        }

        return true;
    }

    public void incrementFailedAttempts() {
        this.failedAttempts++;

        if (this.failedAttempts >= 3) {
            lock();
        }
    }

    public void resetFailedAttempts() {
        this.failedAttempts = 0;
    }

    public void lock() {
        this.locked = true;
        this.lockExpiration = LocalDateTime.now().plusMinutes(10);
    }

    public void unlock() {
        this.locked = false;
        this.lockExpiration = null;
        this.failedAttempts = 0;
    }
}