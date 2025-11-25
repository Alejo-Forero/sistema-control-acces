package com.uptc.report.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeAccessSummaryResponse {
    private String employeeId;
    private String employeeFirstname;
    private String employeeLastname;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<AccessReportResponse> accessReports;
    private long totalAccesses;
    private long totalHoursWorked;
}