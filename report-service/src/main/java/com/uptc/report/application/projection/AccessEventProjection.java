package com.uptc.report.application.projection;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.uptc.report.infrastructure.adapter.out.persistence.entity.AccessReadModel;
import com.uptc.report.infrastructure.adapter.out.persistence.entity.EmployeeInfoEntity;
import com.uptc.report.infrastructure.adapter.out.persistence.jpa.AccessReadModelRepository;
import com.uptc.report.infrastructure.adapter.out.persistence.jpa.EmployeeInfoCacheRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class AccessEventProjection {

    private final AccessReadModelRepository accessReadModelRepository;
    private final EmployeeInfoCacheRepository employeeInfoCacheRepository;

    @Transactional
    public void onCheckInEvent(CheckInEventData event) {
        log.info("Projecting CHECK_IN event for employee: {}", event.getEmployeeId());

        try {
            AccessReadModel readModel = new AccessReadModel();
            readModel.setEmployeeId(event.getEmployeeId());
            readModel.setCheckInTime(event.getAccessDatetime());
            readModel.setCheckOutTime(null);
            readModel.setDurationMinutes(null);
            readModel.setCreatedAt(LocalDateTime.now());
            readModel.setUpdatedAt(LocalDateTime.now());

            accessReadModelRepository.save(readModel);
            log.info("Successfully projected CHECK_IN for employee: {}", event.getEmployeeId());

        } catch (Exception e) {
            log.error("Error projecting CHECK_IN event", e);
            throw e;
        }
    }

    @Transactional
    public void onCheckOutEvent(CheckOutEventData event) {
        log.info("Projecting CHECK_OUT event for employee: {}", event.getEmployeeId());

        try {
            Optional<AccessReadModel> optionalAccess = accessReadModelRepository
                    .findPendingCheckOut(event.getEmployeeId());

            if (optionalAccess.isEmpty()) {
                log.warn("No active check-in found for employee: {}", event.getEmployeeId());
                return;
            }

            AccessReadModel readModel = optionalAccess.get();
            readModel.setCheckOutTime(event.getAccessDatetime());

            Duration duration = Duration.between(readModel.getCheckInTime(), event.getAccessDatetime());
            readModel.setDurationMinutes(duration.toMinutes());
            readModel.setUpdatedAt(LocalDateTime.now());

            accessReadModelRepository.save(readModel);
            log.info("Successfully projected CHECK_OUT for employee: {} with duration: {} minutes",
                    event.getEmployeeId(), duration.toMinutes());

        } catch (Exception e) {
            log.error("Error projecting CHECK_OUT event", e);
            throw e;
        }
    }

    @Transactional
    public void onEmployeeCreatedEvent(EmployeeEventData event) {
        log.info("Syncing EMPLOYEE_CREATED to cache: {}", event.getDocument());

        try {
            EmployeeInfoEntity cache = new EmployeeInfoEntity();
            cache.setDocument(event.getDocument());
            cache.setFirstname(event.getFirstname());
            cache.setLastname(event.getLastname());
            cache.setEmail(event.getEmail());
            cache.setPhone(event.getPhone());
            cache.setStatus(event.isStatus());
            cache.setLastUpdated(LocalDateTime.now());

            employeeInfoCacheRepository.save(cache);
            log.info("Successfully synced employee to cache: {}", event.getDocument());

        } catch (Exception e) {
            log.error("Error syncing EMPLOYEE_CREATED event", e);
            throw e;
        }
    }

    @Transactional
    public void onEmployeeUpdatedEvent(EmployeeEventData event) {
        log.info("Updating employee cache: {}", event.getDocument());

        try {
            Optional<EmployeeInfoEntity> optionalCache = employeeInfoCacheRepository
                    .findById(event.getDocument());

            if (optionalCache.isEmpty()) {
                log.warn("Employee not found in cache, creating new entry: {}", event.getDocument());
                onEmployeeCreatedEvent(event);
                return;
            }

            EmployeeInfoEntity cache = optionalCache.get();
            cache.setFirstname(event.getFirstname());
            cache.setLastname(event.getLastname());
            cache.setEmail(event.getEmail());
            cache.setPhone(event.getPhone());
            cache.setStatus(event.isStatus());
            cache.setLastUpdated(LocalDateTime.now());

            employeeInfoCacheRepository.save(cache);
            log.info("Successfully updated employee cache: {}", event.getDocument());

        } catch (Exception e) {
            log.error("Error updating employee cache", e);
            throw e;
        }
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CheckInEventData {
        private String employeeId;
        private LocalDateTime accessDatetime;
        private String eventType;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CheckOutEventData {
        private String employeeId;
        private LocalDateTime accessDatetime;
        private String eventType;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class EmployeeEventData {
        private String document;
        private String firstname;
        private String lastname;
        private String email;
        private String phone;
        private boolean status;
        private String eventType;
    }
}