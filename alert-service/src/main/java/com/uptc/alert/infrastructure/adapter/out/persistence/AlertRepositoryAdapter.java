package com.uptc.alert.infrastructure.adapter.out.persistence;

import com.uptc.alert.domain.model.Alert;
import com.uptc.alert.domain.model.AlertCode;
import com.uptc.alert.domain.model.AlertSeverity;
import com.uptc.alert.domain.port.out.AlertRepository;
import com.uptc.alert.infrastructure.adapter.out.persistence.entity.AlertEntity;
import com.uptc.alert.infrastructure.adapter.out.persistence.jpa.AlertJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AlertRepositoryAdapter implements AlertRepository {

    private final AlertJpaRepository jpaRepository;

    @Override
    public Alert save(Alert alert) {
        AlertEntity entity = toEntity(alert);
        AlertEntity savedEntity = jpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Alert> findById(String id) {
        return jpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public List<Alert> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private AlertEntity toEntity(Alert alert) {
        AlertEntity entity = new AlertEntity();
        entity.setId(alert.getId());
        entity.setTimestamp(alert.getTimestamp());
        entity.setDescription(alert.getDescription());
        entity.setCode(alert.getCode().name());
        entity.setSeverity(alert.getSeverity().name());
        entity.setUserId(alert.getUserId());
        entity.setCreatedAt(alert.getCreatedAt());
        return entity;
    }

    private Alert toDomain(AlertEntity entity) {
        return Alert.builder()
                .id(entity.getId())
                .timestamp(entity.getTimestamp())
                .description(entity.getDescription())
                .code(AlertCode.valueOf(entity.getCode()))
                .severity(AlertSeverity.valueOf(entity.getSeverity()))
                .userId(entity.getUserId())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}