package com.uptc.access.application.usecase;

import com.uptc.access.application.saga.CheckOutRequestedEvent;
import com.uptc.access.domain.model.Access;
import com.uptc.access.domain.port.in.RegisterCheckOutUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.gateway.EventGateway;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegisterCheckOutUseCaseImpl implements RegisterCheckOutUseCase {

    private final EventGateway eventGateway;

    @Override
    public Access registerCheckOut(String employeeId) {
        log.info("Initiating check-out SAGA for employee: {}", employeeId);
        CheckOutRequestedEvent event = new CheckOutRequestedEvent(employeeId);
        eventGateway.publish(event);

        log.info("Check-out SAGA initiated for employee: {}", employeeId);
        return Access.builder()
                .employeeId(employeeId)
                .build();
    }
}