package com.uptc.alert.domain.model;

public enum AlertCode {
    LOGIN_USR_NOT_REGISTERED("User not registered attempting login"),
    LOGIN_USR_ATTEMPS_EXCEEDED("User exceeded login attempts"),
    EMPLOYEE_ALREADY_ENTERED("Employee already has active entry"),
    EMPLOYEE_ALREADY_LEFT("Employee already has exit registered"),
    ACCESS_DENIED("Access denied to employee");

    private final String description;

    AlertCode(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}