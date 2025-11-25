package com.uptc.report.infrastructure.adapter.out.persistence;

import com.uptc.report.domain.model.AccessReport;
import com.uptc.report.domain.port.out.AccessReportRepository;
import com.uptc.report.infrastructure.adapter.out.persistence.entity.AccessReadModel;
import com.uptc.report.infrastructure.adapter.out.persistence.jpa.AccessReadModelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Repository
@RequiredArgsConstructor
public class AccessReportRepositoryAdapter implements AccessReportRepository {

    private final AccessReadModelRepository jpaRepository;

    @Override
    @Transactional
    public void saveCheckIn(String employeeId, LocalDateTime checkInTime) {
        log.debug("Saving check-in for employee: {} at {}", employeeId, checkInTime);

        AccessReadModel entity = AccessReadModel.builder()
                .employeeId(employeeId)
                .checkInTime(checkInTime)
                .build();

        jpaRepository.save(entity);
    }

    @Override
    @Transactional
    public void updateCheckOut(String employeeId, LocalDateTime checkInTime, LocalDateTime checkOutTime) {
        log.debug("Updating check-out for employee: {} at {}", employeeId, checkOutTime);

        jpaRepository.findByEmployeeAndCheckInTime(employeeId, checkInTime)
                .ifPresent(entity -> {
                    entity.setCheckOutTime(checkOutTime);
                    jpaRepository.save(entity);
                });
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccessReport> findByDate(LocalDate date) {
        LocalDateTime dateTime = date.atStartOfDay();
        List<AccessReadModel> entities = jpaRepository.findByCheckInDate(dateTime);

        return entities.stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccessReport> findByEmployeeAndDateRange(String employeeId, LocalDate startDate, LocalDate endDate) {
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        List<AccessReadModel> entities = jpaRepository.findByEmployeeAndDateRange(
                employeeId, startDateTime, endDateTime);

        return entities.stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AccessReport> findPendingCheckOut(String employeeId) {
        return jpaRepository.findPendingCheckOut(employeeId)
                .map(this::mapToDomain);
    }

    private AccessReport mapToDomain(AccessReadModel entity) {
        Duration duration = null;
        if (entity.getCheckInTime() != null && entity.getCheckOutTime() != null) {
            duration = Duration.between(entity.getCheckInTime(), entity.getCheckOutTime());
        }

        return AccessReport.builder()
                .employeeId(entity.getEmployeeId())
                .checkInTime(entity.getCheckInTime())
                .checkOutTime(entity.getCheckOutTime())
                .duration(duration)
                .build();
    }
}