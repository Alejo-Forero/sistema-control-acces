package com.uptc.employee.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public class Document {
    private final String value;

    public Document(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Document cannot be empty");
        }
        if (!value.matches("\\d+")) {
            throw new IllegalArgumentException("Document must contain only numbers");
        }
        if (value.length() < 6 || value.length() > 15) {
            throw new IllegalArgumentException("Document must be between 6 and 15 digits");
        }
        this.value = value;
    }
}