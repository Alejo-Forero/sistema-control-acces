package com.uptc.report.domain.model;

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
public class EmployeeAccessSummary {
    private String employeeId;
    private String employeeFirstname;
    private String employeeLastname;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<AccessReport> accessReports;
    private long totalAccesses;
    private long totalHoursWorked;

    public void calculateTotals() {
        this.totalAccesses = accessReports != null ? accessReports.size() : 0;
        this.totalHoursWorked = accessReports != null ?
                accessReports.stream()
                        .filter(report -> report.getDuration() != null)
                        .mapToLong(report -> report.getDuration().toHours())
                        .sum() : 0;
    }
}