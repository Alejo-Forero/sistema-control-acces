package com.uptc.report.infrastructure.adapter.out.persistence.jpa;

import com.uptc.report.infrastructure.adapter.out.persistence.entity.EmployeeInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeInfoJpaRepository extends JpaRepository<EmployeeInfoEntity, String> {
}