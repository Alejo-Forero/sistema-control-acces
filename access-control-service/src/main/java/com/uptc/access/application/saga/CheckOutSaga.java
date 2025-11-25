package com.uptc.access.application.saga;

import com.uptc.access.domain.model.Access;
import com.uptc.access.domain.model.AccessStatus;
import com.uptc.access.domain.model.AccessType;
import com.uptc.access.domain.port.out.AccessRepository;
import com.uptc.access.domain.port.out.EmployeeValidationPort;
import com.uptc.access.domain.port.out.EventPublisher;
import com.uptc.access.infrastructure.event.AccessDeniedEvent;
import com.uptc.access.infrastructure.event.CheckOutEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.modelling.saga.SagaEventHandler;
import org.axonframework.modelling.saga.StartSaga;
import org.axonframework.spring.stereotype.Saga;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;


@Slf4j
@Saga
public class CheckOutSaga {
    @Autowired
    private transient EmployeeValidationPort employeeValidationPort;
    @Autowired
    private transient AccessRepository accessRepository;
    @Autowired
    private transient EventPublisher eventPublisher;

    @StartSaga
    @SagaEventHandler(associationProperty = "employeeId")
    public void handle(CheckOutRequestedEvent event) {
        log.info("SAGA: Check-out requested for employee: {}", event.getEmployeeId());

        try {
            if (!employeeValidationPort.employeeExists(event.getEmployeeId())) {
                log.warn("SAGA: Employee not found: {}", event.getEmployeeId());
                publishAccessDenied(
                        event.getEmployeeId(),
                        "Employee not found",
                        "EMPLOYEE_NOT_FOUND"
                );
                return;
            }

            AccessStatus status = accessRepository.getAccessStatus(event.getEmployeeId());
            if (!status.isHasActiveEntry()) {
                log.warn("SAGA: Employee already left: {}", event.getEmployeeId());
                publishAccessDenied(
                        event.getEmployeeId(),
                        "Employee doesn't have active entry",
                        "EMPLOYEE_ALREADY_LEFT"
                );
                return;
            }

            Access access = Access.builder()
                    .employeeId(event.getEmployeeId())
                    .accessDatetime(LocalDateTime.now())
                    .accessType(AccessType.EXIT)
                    .createdAt(LocalDateTime.now())
                    .build();

            Access savedAccess = accessRepository.save(access);

            CheckOutEvent checkOutEvent = new CheckOutEvent(event.getEmployeeId());
            checkOutEvent.setAccessDatetime(savedAccess.getAccessDatetime());
            eventPublisher.publish(checkOutEvent);

            log.info("SAGA: Check-out completed successfully for employee: {}", event.getEmployeeId());

        } catch (Exception e) {
            log.error("SAGA: Error during check-out process", e);
            publishAccessDenied(
                    event.getEmployeeId(),
                    "Internal error: " + e.getMessage(),
                    "INTERNAL_ERROR"
            );
        }
    }

    private void publishAccessDenied(String employeeId, String reason, String alertCode) {
        log.info("SAGA: Publishing ACCESS_DENIED event - Employee: {}, Reason: {}, Code: {}",
                employeeId, reason, alertCode);

        AccessDeniedEvent event = new AccessDeniedEvent(employeeId, reason, alertCode);
        eventPublisher.publish(event);

        log.info("SAGA: ACCESS_DENIED event published successfully");
    }
}