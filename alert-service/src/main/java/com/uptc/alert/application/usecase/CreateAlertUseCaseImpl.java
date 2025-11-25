package com.uptc.alert.application.usecase;

import com.uptc.alert.domain.model.Alert;
import com.uptc.alert.domain.model.AlertCode;
import com.uptc.alert.domain.model.AlertSeverity;
import com.uptc.alert.domain.port.in.CreateAlertUseCase;
import com.uptc.alert.domain.port.out.AlertRepository;
import com.uptc.alert.domain.service.AlertClassificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateAlertUseCaseImpl implements CreateAlertUseCase {

    private final AlertRepository alertRepository;
    private final AlertClassificationService classificationService;

    @Override
    @Transactional
    public Alert createAlert(LocalDateTime timestamp, String description,
                             AlertCode code, String userId) {
        log.info("Creating alert with code: {} for user: {}", code, userId);

        AlertSeverity severity = classificationService.determineSeverity(code);

        Alert alert = Alert.builder()
                .id(UUID.randomUUID().toString())
                .timestamp(timestamp)
                .description(description)
                .code(code)
                .severity(severity)
                .userId(userId)
                .createdAt(LocalDateTime.now())
                .build();

        Alert savedAlert = alertRepository.save(alert);
        log.info("Alert created successfully with ID: {}", savedAlert.getId());

        return savedAlert;
    }
}