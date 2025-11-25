package com.uptc.report.infrastructure.adapter.out.persistence.jpa;

import com.uptc.report.infrastructure.adapter.out.persistence.entity.EmployeeInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeInfoCacheRepository extends JpaRepository<EmployeeInfoEntity, String> {

    List<EmployeeInfoEntity> findByStatus(boolean status);
}