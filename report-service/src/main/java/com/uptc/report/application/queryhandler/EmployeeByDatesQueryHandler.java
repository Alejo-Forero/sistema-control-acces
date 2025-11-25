package com.uptc.report.application.queryhandler;

import com.uptc.report.domain.model.AccessReport;
import com.uptc.report.domain.model.EmployeeAccessSummary;
import com.uptc.report.domain.port.in.GenerateEmployeeReportByDatesUseCase;
import com.uptc.report.domain.port.out.AccessReportRepository;
import com.uptc.report.domain.port.out.EmployeeInfo;
import com.uptc.report.domain.port.out.EmployeeInfoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeByDatesQueryHandler implements GenerateEmployeeReportByDatesUseCase {
    private final AccessReportRepository accessReportRepository;
    private final EmployeeInfoRepository employeeInfoRepository;

    @Override
    @Transactional(readOnly = true)
    public EmployeeAccessSummary generateReport(String employeeId, LocalDate startDate, LocalDate endDate) {
        log.info("Generating report for employee: {} from {} to {}", employeeId, startDate, endDate);

        List<AccessReport> reports = accessReportRepository
                .findByEmployeeAndDateRange(employeeId, startDate, endDate);

        EmployeeInfo empInfo = employeeInfoRepository.findByDocument(employeeId)
                .orElse(EmployeeInfo.builder()
                        .document(employeeId)
                        .firstname("Unknown")
                        .lastname("Employee")
                        .build());

        EmployeeAccessSummary summary = EmployeeAccessSummary.builder()
                .employeeId(employeeId)
                .employeeFirstname(empInfo.getFirstname())
                .employeeLastname(empInfo.getLastname())
                .startDate(startDate)
                .endDate(endDate)
                .accessReports(reports)
                .build();

        summary.calculateTotals();

        log.info("Generated summary with {} access records for employee: {}",
                reports.size(), employeeId);
        return summary;
    }
}
