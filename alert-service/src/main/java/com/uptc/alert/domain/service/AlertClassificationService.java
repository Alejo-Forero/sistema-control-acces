package com.uptc.alert.domain.service;

import com.uptc.alert.domain.model.AlertCode;
import com.uptc.alert.domain.model.AlertSeverity;
import org.springframework.stereotype.Service;

@Service
public class AlertClassificationService {

    public AlertSeverity determineSeverity(AlertCode code) {
        return switch (code) {
            case LOGIN_USR_NOT_REGISTERED -> AlertSeverity.MEDIUM;
            case LOGIN_USR_ATTEMPS_EXCEEDED -> AlertSeverity.HIGH;
            case EMPLOYEE_ALREADY_ENTERED, EMPLOYEE_ALREADY_LEFT -> AlertSeverity.MEDIUM;
            case ACCESS_DENIED -> AlertSeverity.HIGH;
        };
    }
}