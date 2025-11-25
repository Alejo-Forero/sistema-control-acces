package com.uptc.alert.domain.port.out;

import com.uptc.alert.domain.model.Alert;

import java.util.List;
import java.util.Optional;

public interface AlertRepository {
    Alert save(Alert alert);
    Optional<Alert> findById(String id);
    List<Alert> findAll();
}
