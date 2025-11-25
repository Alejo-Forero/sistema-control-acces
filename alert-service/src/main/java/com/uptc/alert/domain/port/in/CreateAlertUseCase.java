package com.uptc.alert.domain.port.in;

import com.uptc.alert.domain.model.Alert;
import com.uptc.alert.domain.model.AlertCode;

import java.time.LocalDateTime;

public interface CreateAlertUseCase {
    Alert createAlert(LocalDateTime timestamp, String description,
                      AlertCode code, String userId);
}