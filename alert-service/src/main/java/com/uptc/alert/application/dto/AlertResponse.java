package com.uptc.alert.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlertResponse {
    private String id;
    private LocalDateTime timestamp;
    private String description;
    private String code;
    private String severity;
    private String userId;
    private LocalDateTime createdAt;
}