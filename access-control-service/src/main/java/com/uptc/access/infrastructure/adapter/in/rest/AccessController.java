package com.uptc.access.infrastructure.adapter.in.rest;

import com.uptc.access.application.dto.AccessResponse;
import com.uptc.access.application.dto.CheckInRequest;
import com.uptc.access.application.dto.CheckOutRequest;
import com.uptc.access.domain.model.Access;
import com.uptc.access.domain.port.in.RegisterCheckInUseCase;
import com.uptc.access.domain.port.in.RegisterCheckOutUseCase;
import com.uptc.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/access")
@RequiredArgsConstructor
@Tag(name = "Access Control", description = "Access control endpoints with SAGA pattern")
public class AccessController {

    private final RegisterCheckInUseCase registerCheckInUseCase;
    private final RegisterCheckOutUseCase registerCheckOutUseCase;

    @PostMapping("/usercheckin")
    @Operation(summary = "Register check-in", description = "Register employee entry using SAGA pattern")
    public ResponseEntity<ApiResponse<AccessResponse>> checkIn(@Valid @RequestBody CheckInRequest request) {
        log.info("POST /access/usercheckin - Check-in for employee: {}", request.getEmployeeId());

        Access access = registerCheckInUseCase.registerCheckIn(request.getEmployeeId());

        AccessResponse response = AccessResponse.builder()
                .employeeId(access.getEmployeeId())
                .accessType("ENTRY")
                .accessDatetime(LocalDateTime.now())
                .message("Check-in SAGA initiated successfully")
                .build();

        return ResponseEntity.ok(ApiResponse.success(response, "Check-in process initiated"));
    }

    @PostMapping("/usercheckout")
    @Operation(summary = "Register check-out", description = "Register employee exit using SAGA pattern")
    public ResponseEntity<ApiResponse<AccessResponse>> checkOut(@Valid @RequestBody CheckOutRequest request) {
        log.info("POST /access/usercheckout - Check-out for employee: {}", request.getEmployeeId());

        Access access = registerCheckOutUseCase.registerCheckOut(request.getEmployeeId());

        AccessResponse response = AccessResponse.builder()
                .employeeId(access.getEmployeeId())
                .accessType("EXIT")
                .accessDatetime(LocalDateTime.now())
                .message("Check-out SAGA initiated successfully")
                .build();

        return ResponseEntity.ok(ApiResponse.success(response, "Check-out process initiated"));
    }
}