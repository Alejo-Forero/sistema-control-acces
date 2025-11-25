package com.uptc.access.infrastructure.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AccessDeniedEvent extends DomainEvent {
    private String employeeId;
    private String reason;
    private String alertCode;

    public AccessDeniedEvent(String employeeId, String reason, String alertCode) {
        super(EventType.ACCESS_DENIED);
        this.employeeId = employeeId;
        this.reason = reason;
        this.alertCode = alertCode;
    }

    public AccessDeniedEvent(String employeeId) {
        super(EventType.ACCESS_DENIED);
        this.employeeId = employeeId;
    }
}