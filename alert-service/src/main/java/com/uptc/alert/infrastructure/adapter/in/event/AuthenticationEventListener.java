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
public class AuthenticationEventListener {

    private final CreateAlertUseCase createAlertUseCase;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "authentication-events", groupId = "alert-service")
    public void handleAuthenticationEvent(String message) {
        try {
            log.info("Received authentication event: {}", message);

            JsonNode event = objectMapper.readTree(message);
            String eventType = event.get("eventType").asText();

            if ("AUTHENTICATION_FAILED".equals(eventType)) {
                String alertCode = event.has("alertCode") ? event.get("alertCode").asText() : null;

                if (alertCode != null) {
                    Long userId = event.get("userId").asLong();
                    String reason = event.get("reason").asText();

                    AlertCode code = switch (alertCode) {
                        case "LOGIN_USR_NOT_REGISTERED" -> AlertCode.LOGIN_USR_NOT_REGISTERED;
                        case "LOGIN_USR_ATTEMPS_EXCEEDED" -> AlertCode.LOGIN_USR_ATTEMPS_EXCEEDED;
                        default -> null;
                    };

                    if (code != null) {
                        createAlertUseCase.createAlert(
                                LocalDateTime.now(),
                                reason,
                                code,
                                userId.toString()
                        );
                    }
                }
            }

        } catch (Exception e) {
            log.error("Error processing authentication event", e);
        }
    }
}
