package com.uptc.report.domain.port.in;

import com.uptc.report.domain.model.AccessReport;
import java.time.LocalDate;
import java.util.List;

public interface GenerateEmployeesByDateReportUseCase {
    List<AccessReport> generateReport(LocalDate date);
}
