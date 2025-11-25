package com.uptc.report.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessReport {
    private String employeeId;
    private String employeeFirstname;
    private String employeeLastname;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private Duration duration;

    public String getFormattedDuration() {
        if (duration == null) {
            return "En instalaciones";
        }
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        return String.format("%d horas y %d minutos", hours, minutes);
    }

    public boolean isCheckOutPending() {
        return checkOutTime == null;
    }
}