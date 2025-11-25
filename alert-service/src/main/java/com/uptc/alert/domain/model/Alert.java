package com.uptc.alert.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Alert {
    private String id;
    private LocalDateTime timestamp;
    private String description;
    private AlertCode code;
    private AlertSeverity severity;
    private String userId;
    private LocalDateTime createdAt;
}
