package com.uptc.report.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessReportResponse {
    private String employeeId;
    private String employeeFirstname;
    private String employeeLastname;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private String duration;
    private boolean checkOutPending;
}