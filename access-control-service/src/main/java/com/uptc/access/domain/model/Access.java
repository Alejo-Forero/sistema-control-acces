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
public class Access {
    private Long id;
    private String employeeId;
    private LocalDateTime accessDatetime;
    private AccessType accessType;
    private LocalDateTime createdAt;

    public boolean isCheckIn() {
        return accessType == AccessType.ENTRY;
    }

    public boolean isCheckOut() {
        return accessType == AccessType.EXIT;
    }
}