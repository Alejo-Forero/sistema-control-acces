package com.uptc.alert.application.usecase;

import com.uptc.alert.domain.model.Alert;
import com.uptc.alert.domain.port.in.FindAlertsUseCase;
import com.uptc.alert.domain.port.out.AlertRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class FindAlertsUseCaseImpl implements FindAlertsUseCase {

    private final AlertRepository alertRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Alert> findAll() {
        log.info("Finding all alerts");
        return alertRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Alert> findById(String id) {
        log.info("Finding alert by ID: {}", id);
        return alertRepository.findById(id);
    }
}