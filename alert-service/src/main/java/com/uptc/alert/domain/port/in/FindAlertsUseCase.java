package com.uptc.alert.domain.port.in;

import com.uptc.alert.domain.model.Alert;

import java.util.List;
import java.util.Optional;

public interface FindAlertsUseCase {
    List<Alert> findAll();
    Optional<Alert> findById(String id);
}