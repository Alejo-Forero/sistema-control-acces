package com.uptc.alert.infrastructure.adapter.in.rest;

import com.uptc.alert.application.dto.AlertResponse;
import com.uptc.alert.domain.model.Alert;
import com.uptc.alert.domain.port.in.FindAlertsUseCase;
import com.uptc.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/alert")
@RequiredArgsConstructor
@Tag(name = "Alert", description = "Alert management endpoints")
public class AlertController {

    private final FindAlertsUseCase findAlertsUseCase;

    @GetMapping
    @Operation(summary = "Get all alerts", description = "Retrieve all alerts from the system")
    public ResponseEntity<ApiResponse<List<AlertResponse>>> getAllAlerts() {
        log.info("GET /alert - Finding all alerts");

        List<Alert> alerts = findAlertsUseCase.findAll();

        List<AlertResponse> responses = alerts.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses, "Alerts retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get alert by ID", description = "Retrieve a specific alert by its ID")
    public ResponseEntity<ApiResponse<AlertResponse>> getAlertById(@PathVariable String id) {
        log.info("GET /alert/{} - Finding alert by ID", id);

        Alert alert = findAlertsUseCase.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found with ID: " + id));

        AlertResponse response = toResponse(alert);
        return ResponseEntity.ok(ApiResponse.success(response, "Alert retrieved successfully"));
    }

    private AlertResponse toResponse(Alert alert) {
        return AlertResponse.builder()
                .id(alert.getId())
                .timestamp(alert.getTimestamp())
                .description(alert.getDescription())
                .code(alert.getCode().name())
                .severity(alert.getSeverity().name())
                .userId(alert.getUserId())
                .createdAt(alert.getCreatedAt())
                .build();
    }
}