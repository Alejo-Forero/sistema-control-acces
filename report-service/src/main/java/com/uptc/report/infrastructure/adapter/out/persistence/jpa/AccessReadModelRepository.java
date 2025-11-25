package com.uptc.report.infrastructure.adapter.out.persistence.jpa;

import com.uptc.report.infrastructure.adapter.out.persistence.entity.AccessReadModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccessReadModelRepository extends JpaRepository<AccessReadModel, Long> {

    @Query("SELECT a FROM AccessReadModel a WHERE DATE(a.checkInTime) = DATE(:date) ORDER BY a.checkInTime")
    List<AccessReadModel> findByCheckInDate(@Param("date") LocalDateTime date);

    @Query("SELECT a FROM AccessReadModel a WHERE a.employeeId = :employeeId " +
            "AND DATE(a.checkInTime) BETWEEN DATE(:startDate) AND DATE(:endDate) " +
            "ORDER BY a.checkInTime")
    List<AccessReadModel> findByEmployeeAndDateRange(
            @Param("employeeId") String employeeId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    @Query("SELECT a FROM AccessReadModel a WHERE a.employeeId = :employeeId " +
            "AND a.checkOutTime IS NULL ORDER BY a.checkInTime DESC")
    Optional<AccessReadModel> findPendingCheckOut(@Param("employeeId") String employeeId);

    @Query("SELECT a FROM AccessReadModel a WHERE a.employeeId = :employeeId " +
            "AND a.checkInTime = :checkInTime")
    Optional<AccessReadModel> findByEmployeeAndCheckInTime(
            @Param("employeeId") String employeeId,
            @Param("checkInTime") LocalDateTime checkInTime);
}

