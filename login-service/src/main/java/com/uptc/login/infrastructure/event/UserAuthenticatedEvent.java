package com.uptc.login.infrastructure.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserAuthenticatedEvent extends DomainEvent {
    private Long userId;

    public UserAuthenticatedEvent(Long userId) {
        super(EventType.USER_AUTHENTICATED);
        this.userId = userId;
    }
}