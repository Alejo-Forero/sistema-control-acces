package com.uptc.report.domain.port.out;

import java.util.Optional;

public interface EmployeeInfoRepository {
    Optional<EmployeeInfo> findByDocument(String document);
    void saveOrUpdate(EmployeeInfo employeeInfo);
}