package com.uptc.access.infrastructure.adapter.out.persistence.jpa;

import com.uptc.access.infrastructure.adapter.out.persistence.entity.AccessEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AccessJpaRepository extends JpaRepository<AccessEntity, Long> {

    List<AccessEntity> findByEmployeeId(String employeeId);

    List<AccessEntity> findByEmployeeIdOrderByAccessDatetimeDesc(String employeeId);

    List<AccessEntity> findByEmployeeIdAndAccessType(String employeeId, String accessType);

    List<AccessEntity> findByAccessDatetimeBetween(LocalDateTime start, LocalDateTime end);

    List<AccessEntity> findByEmployeeIdAndAccessDatetimeBetween(
            String employeeId,
            LocalDateTime start,
            LocalDateTime end
    );


    long countByEmployeeId(String employeeId);

    boolean existsByEmployeeId(String employeeId);
}