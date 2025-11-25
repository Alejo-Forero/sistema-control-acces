package com.uptc.login.infrastructure.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AuthenticationFailedEvent extends DomainEvent {
    private Long userId;
    private String reason;
    private String alertCode;

    public AuthenticationFailedEvent(Long userId, String reason) {
        super(EventType.AUTHENTICATION_FAILED);
        this.userId = userId;
        this.reason = reason;
    }
}