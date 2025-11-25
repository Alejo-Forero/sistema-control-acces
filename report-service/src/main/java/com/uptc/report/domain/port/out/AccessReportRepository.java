package com.uptc.report.domain.port.out;

import com.uptc.report.domain.model.AccessReport;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
public interface AccessReportRepository {
    void saveCheckIn(String employeeId, LocalDateTime checkInTime);
    void updateCheckOut(String employeeId, LocalDateTime checkInTime, LocalDateTime checkOutTime);
    List<AccessReport> findByDate(LocalDate date);
    List<AccessReport> findByEmployeeAndDateRange(String employeeId, LocalDate startDate, LocalDate endDate);
    Optional<AccessReport> findPendingCheckOut(String employeeId);
}