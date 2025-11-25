package com.uptc.access.infrastructure.event;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CheckOutEvent extends DomainEvent {
    private String employeeId;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime accessDatetime;

    public CheckOutEvent(String employeeId) {
        super(EventType.CHECK_OUT);
        this.employeeId = employeeId;
    }
}