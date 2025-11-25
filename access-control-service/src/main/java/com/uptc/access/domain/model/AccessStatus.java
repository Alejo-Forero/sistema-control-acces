package com.uptc.access.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessStatus {
    private String employeeId;
    private boolean hasActiveEntry;
    private LocalDateTime lastEntryTime;
    private LocalDateTime lastExitTime;

    public boolean canCheckIn() {
        return !hasActiveEntry;
    }

    public boolean canCheckOut() {
        return hasActiveEntry;
    }
}