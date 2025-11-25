package com.uptc.employee.infrastructure.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeDeactivatedEvent extends DomainEvent {
    private String document;

    public EmployeeDeactivatedEvent(String document) {
        super(EventType.EMPLOYEE_DEACTIVATED);
        this.document = document;
    }
}