package com.uptc.alert.infrastructure.adapter.out.persistence.jpa;

import com.uptc.alert.infrastructure.adapter.out.persistence.entity.AlertEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AlertJpaRepository extends JpaRepository<AlertEntity, String> {


    List<AlertEntity> findByCode(String code);


    List<AlertEntity> findByUserId(String userId);

    List<AlertEntity> findBySeverity(String severity);


    List<AlertEntity> findByTimestampBetween(LocalDateTime start, LocalDateTime end);


    List<AlertEntity> findAllByOrderByTimestampDesc();


    List<AlertEntity> findByUserIdAndCode(String userId, String code);

    long countByCode(String code);
    long countByUserId(String userId);
}