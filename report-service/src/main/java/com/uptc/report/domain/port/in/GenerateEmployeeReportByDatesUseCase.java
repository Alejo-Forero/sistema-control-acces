package com.uptc.report.domain.port.in;

import com.uptc.report.domain.model.EmployeeAccessSummary;
import java.time.LocalDate;

public interface GenerateEmployeeReportByDatesUseCase {
    EmployeeAccessSummary generateReport(String employeeId, LocalDate startDate, LocalDate endDate);
}