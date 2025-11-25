package com.uptc.report.application.queryhandler;

import com.uptc.report.domain.model.AccessReport;
import com.uptc.report.domain.port.in.GenerateEmployeesByDateReportUseCase;
import com.uptc.report.domain.port.out.AccessReportRepository;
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
public class EmployeesByDateQueryHandler implements GenerateEmployeesByDateReportUseCase {

    private final AccessReportRepository accessReportRepository;
    private final EmployeeInfoRepository employeeInfoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AccessReport> generateReport(LocalDate date) {
        log.info("Generating report for all employees on date: {}", date);

        List<AccessReport> reports = accessReportRepository.findByDate(date);

        // Enrich with employee information
        reports.forEach(report -> {
            employeeInfoRepository.findByDocument(report.getEmployeeId())
                    .ifPresent(empInfo -> {
                        report.setEmployeeFirstname(empInfo.getFirstname());
                        report.setEmployeeLastname(empInfo.getLastname());
                    });
        });

        log.info("Generated report with {} records for date: {}", reports.size(), date);
        return reports;
    }
}