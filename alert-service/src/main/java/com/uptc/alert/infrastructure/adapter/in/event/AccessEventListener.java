package com.uptc.alert.infrastructure.adapter.in.event;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.uptc.alert.domain.model.AlertCode;
import com.uptc.alert.domain.port.in.CreateAlertUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class AccessEventListener {

    private final CreateAlertUseCase createAlertUseCase;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "access-events", groupId = "alert-service")
    public void handleAccessEvent(String message) {
        try {
            log.info("Received access event: {}", message);

            JsonNode event = objectMapper.readTree(message);

            String eventType = null;
            if (event.has("eventType") && !event.get("eventType").isNull()) {
                eventType = event.get("eventType").asText();
            }

            log.info("Event type: {}", eventType);

            String alertCode = event.has("alertCode") && !event.get("alertCode").isNull()
                    ? event.get("alertCode").asText()
                    : null;

            log.info("Alert code: {}", alertCode);

            if ("ACCESS_DENIED".equals(eventType) || alertCode != null) {

                if (alertCode != null) {
                    String employeeId = event.has("employeeId") && !event.get("employeeId").isNull()
                            ? event.get("employeeId").asText()
                            : "UNKNOWN";

                    String reason = event.has("reason") && !event.get("reason").isNull()
                            ? event.get("reason").asText()
                            : "No reason provided";

                    log.info("Creating alert - Code: {}, Employee: {}, Reason: {}",
                            alertCode, employeeId, reason);

                    AlertCode code = switch (alertCode) {
                        case "EMPLOYEE_ALREADY_ENTERED" -> AlertCode.EMPLOYEE_ALREADY_ENTERED;
                        case "EMPLOYEE_ALREADY_LEFT" -> AlertCode.EMPLOYEE_ALREADY_LEFT;
                        case "EMPLOYEE_NOT_FOUND" -> AlertCode.ACCESS_DENIED;
                        case "EMPLOYEE_NOT_ACTIVE" -> AlertCode.ACCESS_DENIED;
                        default -> AlertCode.ACCESS_DENIED;
                    };

                    createAlertUseCase.createAlert(
                            LocalDateTime.now(),
                            reason,
                            code,
                            employeeId
                    );

                    log.info("Alert created successfully for employee: {}", employeeId);
                } else {
                    log.warn("ACCESS_DENIED event without alertCode: {}", message);
                }
            } else {
                log.debug("Event type {} does not require alert processing", eventType);
            }

        } catch (Exception e) {
            log.error("Error processing access event: {}", message, e);
        }
    }
}