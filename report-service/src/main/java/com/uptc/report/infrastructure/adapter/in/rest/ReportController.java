package com.uptc.report.infrastructure.adapter.in.rest;

import com.uptc.report.application.dto.*;
import com.uptc.report.domain.model.AccessReport;
import com.uptc.report.domain.model.EmployeeAccessSummary;
import com.uptc.report.domain.port.in.GenerateEmployeeReportByDatesUseCase;
import com.uptc.report.domain.port.in.GenerateEmployeesByDateReportUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/access")
@RequiredArgsConstructor
@Tag(name = "Reports", description = "Access reports API")
public class ReportController {

    private final GenerateEmployeesByDateReportUseCase generateEmployeesByDateReport;
    private final GenerateEmployeeReportByDatesUseCase generateEmployeeReportByDates;

    @GetMapping("/allemployeesbydate")
    @Operation(summary = "Generate report of all employees by specific date")
    public ResponseEntity<List<AccessReportResponse>> getAllEmployeesByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        log.info("REST request to generate report for all employees on date: {}", date);

        List<AccessReport> reports = generateEmployeesByDateReport.generateReport(date);

        List<AccessReportResponse> response = reports.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        log.info("Returning {} access reports for date: {}", response.size(), date);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/employeebydates")
    @Operation(summary = "Generate report for specific employee by date range")
    public ResponseEntity<EmployeeAccessSummaryResponse> getEmployeeByDates(
            @RequestParam String document,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        log.info("REST request to generate report for employee: {} from {} to {}",
                document, startDate, endDate);

        EmployeeAccessSummary summary = generateEmployeeReportByDates
                .generateReport(document, startDate, endDate);

        EmployeeAccessSummaryResponse response = mapToSummaryResponse(summary);

        log.info("Returning summary with {} access records for employee: {}",
                response.getTotalAccesses(), document);
        return ResponseEntity.ok(response);
    }

    // Mappers
    private AccessReportResponse mapToResponse(AccessReport report) {
        return AccessReportResponse.builder()
                .employeeId(report.getEmployeeId())
                .employeeFirstname(report.getEmployeeFirstname())
                .employeeLastname(report.getEmployeeLastname())
                .checkInTime(report.getCheckInTime())
                .checkOutTime(report.getCheckOutTime())
                .duration(report.getFormattedDuration())
                .checkOutPending(report.isCheckOutPending())
                .build();
    }

    private EmployeeAccessSummaryResponse mapToSummaryResponse(EmployeeAccessSummary summary) {
        List<AccessReportResponse> accessReports = summary.getAccessReports().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return EmployeeAccessSummaryResponse.builder()
                .employeeId(summary.getEmployeeId())
                .employeeFirstname(summary.getEmployeeFirstname())
                .employeeLastname(summary.getEmployeeLastname())
                .startDate(summary.getStartDate())
                .endDate(summary.getEndDate())
                .accessReports(accessReports)
                .totalAccesses(summary.getTotalAccesses())
                .totalHoursWorked(summary.getTotalHoursWorked())
                .build();
    }
}