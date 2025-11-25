package com.uptc.employee.infrastructure.event;

import com.uptc.common.event.DomainEvent;
import com.uptc.common.event.EventType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeCreatedEvent extends DomainEvent {
    private String document;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private Boolean status;

    public EmployeeCreatedEvent(String document) {
        super(EventType.EMPLOYEE_CREATED);
        this.document = document;
    }
}
