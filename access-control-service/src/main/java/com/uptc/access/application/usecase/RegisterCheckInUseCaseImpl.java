package com.uptc.access.application.usecase;

import com.uptc.access.application.saga.CheckInRequestedEvent;
import com.uptc.access.domain.model.Access;
import com.uptc.access.domain.port.in.RegisterCheckInUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.gateway.EventGateway;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegisterCheckInUseCaseImpl implements RegisterCheckInUseCase {

    private final EventGateway eventGateway;

    @Override
    public Access registerCheckIn(String employeeId) {
        log.info("Initiating check-in SAGA for employee: {}", employeeId);
        CheckInRequestedEvent event = new CheckInRequestedEvent(employeeId);
        eventGateway.publish(event);

        log.info("Check-in SAGA initiated for employee: {}", employeeId);

        return Access.builder()
                .employeeId(employeeId)
                .build();
    }
}