package com.uptc.report.infrastructure.adapter.out.persistence;

import com.uptc.report.domain.port.out.EmployeeInfo;
import com.uptc.report.domain.port.out.EmployeeInfoRepository;
import com.uptc.report.infrastructure.adapter.out.persistence.entity.EmployeeInfoEntity;
import com.uptc.report.infrastructure.adapter.out.persistence.jpa.EmployeeInfoJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class EmployeeInfoRepositoryAdapter implements EmployeeInfoRepository {

    private final EmployeeInfoJpaRepository jpaRepository;

    @Override
    @Transactional(readOnly = true)
    public Optional<EmployeeInfo> findByDocument(String document) {
        return jpaRepository.findById(document)
                .map(this::mapToDomain);
    }

    @Override
    @Transactional
    public void saveOrUpdate(EmployeeInfo employeeInfo) {
        log.debug("Saving/updating employee info for: {}", employeeInfo.getDocument());

        EmployeeInfoEntity entity = EmployeeInfoEntity.builder()
                .document(employeeInfo.getDocument())
                .firstname(employeeInfo.getFirstname())
                .lastname(employeeInfo.getLastname())
                .email(employeeInfo.getEmail())
                .phone(employeeInfo.getPhone())
                .status(employeeInfo.getStatus())
                .build();

        jpaRepository.save(entity);
    }

    private EmployeeInfo mapToDomain(EmployeeInfoEntity entity) {
        return EmployeeInfo.builder()
                .document(entity.getDocument())
                .firstname(entity.getFirstname())
                .lastname(entity.getLastname())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .status(entity.getStatus())
                .build();
    }
}