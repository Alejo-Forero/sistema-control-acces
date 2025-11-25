package com.uptc.employee.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private Document document;
    private String firstname;
    private String lastname;
    private Email email;
    private PhoneNumber phone;
    private boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void activate() {
        this.status = true;
    }

    public void deactivate() {
        this.status = false;
    }

    public boolean isActive() {
        return this.status;
    }

    public String getFullName() {
        return firstname + " " + lastname;
    }
}