package com.uptc.employee.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public class PhoneNumber {
    private final String value;

    public PhoneNumber(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty");
        }
        String cleanedValue = value.replaceAll("[^0-9]", "");

        if (cleanedValue.length() < 7 || cleanedValue.length() > 15) {
            throw new IllegalArgumentException("Phone number must be between 7 and 15 digits");
        }
        this.value = cleanedValue;
    }
}
