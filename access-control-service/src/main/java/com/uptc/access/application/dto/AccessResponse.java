package com.uptc.access.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessResponse {
    private String employeeId;
    private String accessType;
    private LocalDateTime accessDatetime;
    private String message;
}