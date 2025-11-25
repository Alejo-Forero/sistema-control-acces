package com.uptc.access.infrastructure.adapter.out.persistence;

import com.uptc.access.domain.model.Access;
import com.uptc.access.domain.model.AccessStatus;
import com.uptc.access.domain.model.AccessType;
import com.uptc.access.domain.port.out.AccessRepository;
import com.uptc.access.infrastructure.adapter.out.persistence.entity.AccessEntity;
import com.uptc.access.infrastructure.adapter.out.persistence.jpa.AccessJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AccessRepositoryAdapter implements AccessRepository {

    private final AccessJpaRepository jpaRepository;

    @Override
    public Access save(Access access) {
        AccessEntity entity = toEntity(access);
        AccessEntity savedEntity = jpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Access> findById(Long id) {
        return jpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public List<Access> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Access> findByEmployeeId(String employeeId) {
        return jpaRepository.findByEmployeeId(employeeId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public AccessStatus getAccessStatus(String employeeId) {
        List<AccessEntity> accesses = jpaRepository.findByEmployeeIdOrderByAccessDatetimeDesc(employeeId);

        if (accesses.isEmpty()) {
            return AccessStatus.builder()
                    .employeeId(employeeId)
                    .hasActiveEntry(false)
                    .build();
        }

        AccessEntity lastAccess = accesses.get(0);
        boolean hasActiveEntry = "ENTRY".equals(lastAccess.getAccessType());

        LocalDateTime lastEntryTime = null;
        LocalDateTime lastExitTime = null;

        for (AccessEntity access : accesses) {
            if ("ENTRY".equals(access.getAccessType()) && lastEntryTime == null) {
                lastEntryTime = access.getAccessDatetime();
            }
            if ("EXIT".equals(access.getAccessType()) && lastExitTime == null) {
                lastExitTime = access.getAccessDatetime();
            }
            if (lastEntryTime != null && lastExitTime != null) break;
        }

        return AccessStatus.builder()
                .employeeId(employeeId)
                .hasActiveEntry(hasActiveEntry)
                .lastEntryTime(lastEntryTime)
                .lastExitTime(lastExitTime)
                .build();
    }

    private AccessEntity toEntity(Access access) {
        AccessEntity entity = new AccessEntity();
        entity.setId(access.getId());
        entity.setEmployeeId(access.getEmployeeId());
        entity.setAccessDatetime(access.getAccessDatetime());
        entity.setAccessType(access.getAccessType().name());
        entity.setCreatedAt(access.getCreatedAt());
        return entity;
    }

    private Access toDomain(AccessEntity entity) {
        return Access.builder()
                .id(entity.getId())
                .employeeId(entity.getEmployeeId())
                .accessDatetime(entity.getAccessDatetime())
                .accessType(AccessType.valueOf(entity.getAccessType()))
                .createdAt(entity.getCreatedAt())
                .build();
    }
}