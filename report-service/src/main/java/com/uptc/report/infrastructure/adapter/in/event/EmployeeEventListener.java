package com.uptc.report.infrastructure.adapter.in.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.uptc.report.application.projection.AccessEventProjection;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmployeeEventListener {

    private final AccessEventProjection projection;
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = "employee-events",
            groupId = "report-service-employee-group",
            containerFactory = "employeeKafkaListenerContainerFactory"
    )
    public void consumeEmployeeEvent(String message) {
        log.info("Consumed employee event: {}", message);

        try {
            var eventNode = objectMapper.readTree(message);
            String eventType = eventNode.get("eventType").asText();

            switch (eventType) {
                case "EMPLOYEE_CREATED":
                    handleEmployeeCreatedEvent(message);
                    break;
                case "EMPLOYEE_UPDATED":
                    handleEmployeeUpdatedEvent(message);
                    break;
                case "EMPLOYEE_DEACTIVATED":
                    log.debug("Employee deactivated, no action needed for reports");
                    break;
                default:
                    log.debug("Ignoring event type: {}", eventType);
            }
        } catch (Exception e) {
            log.error("Error processing employee event: {}", message, e);
        }
    }

    private void handleEmployeeCreatedEvent(String message) {
        try {
            AccessEventProjection.EmployeeEventData event =
                    objectMapper.readValue(message, AccessEventProjection.EmployeeEventData.class);
            projection.onEmployeeCreatedEvent(event);
        } catch (Exception e) {
            log.error("Error handling EMPLOYEE_CREATED event", e);
        }
    }

    private void handleEmployeeUpdatedEvent(String message) {
        try {
            AccessEventProjection.EmployeeEventData event =
                    objectMapper.readValue(message, AccessEventProjection.EmployeeEventData.class);
            projection.onEmployeeUpdatedEvent(event);
        } catch (Exception e) {
            log.error("Error handling EMPLOYEE_UPDATED event", e);
        }
    }
}