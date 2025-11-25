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
public class AccessEventListener {

    private final AccessEventProjection projection;
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = "access-events",
            groupId = "report-service-access-group",
            containerFactory = "accessKafkaListenerContainerFactory"
    )
    public void consumeAccessEvent(String message) {
        log.info("Consumed access event: {}", message);

        try {
            // Parse the JSON message
            var eventNode = objectMapper.readTree(message);
            String eventType = eventNode.get("eventType").asText();

            switch (eventType) {
                case "CHECK_IN":
                    handleCheckInEvent(message);
                    break;
                case "CHECK_OUT":
                    handleCheckOutEvent(message);
                    break;
                default:
                    log.debug("Ignoring event type: {}", eventType);
            }
        } catch (Exception e) {
            log.error("Error processing access event: {}", message, e);
        }
    }

    private void handleCheckInEvent(String message) {
        try {
            AccessEventProjection.CheckInEventData event =
                    objectMapper.readValue(message, AccessEventProjection.CheckInEventData.class);
            projection.onCheckInEvent(event);
        } catch (Exception e) {
            log.error("Error handling CHECK_IN event", e);
        }
    }

    private void handleCheckOutEvent(String message) {
        try {
            AccessEventProjection.CheckOutEventData event =
                    objectMapper.readValue(message, AccessEventProjection.CheckOutEventData.class);
            projection.onCheckOutEvent(event);
        } catch (Exception e) {
            log.error("Error handling CHECK_OUT event", e);
        }
    }
}