package com.uptc.login.infrastructure.adapter.out.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.login.domain.port.out.EventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventPublisher implements EventPublisher {

    private final KafkaTemplate<String, DomainEvent> kafkaTemplate;
    private static final String TOPIC = "authentication-events";

    @Override
    public void publish(DomainEvent event) {
        log.info("Publishing event: {} to topic: {}", event.getEventType(), TOPIC);
        kafkaTemplate.send(TOPIC, event);
    }
}