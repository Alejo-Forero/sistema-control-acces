package com.uptc.employee.infrastructure.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeUpdatedEvent extends DomainEvent {
    private String document;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private Boolean status;

    public EmployeeUpdatedEvent(String document) {
        super(EventType.EMPLOYEE_UPDATED);
        this.document = document;
    }
}