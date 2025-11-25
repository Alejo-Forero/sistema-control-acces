package com.uptc.employee.domain.port.out;

import com.uptc.common.event.DomainEvent;

public interface EventPublisher {
    void publish(DomainEvent event);
}