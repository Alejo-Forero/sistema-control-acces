package com.uptc.access.domain.port.out;

import com.uptc.access.domain.model.Access;
import com.uptc.access.domain.model.AccessStatus;
import java.util.List;
import java.util.Optional;

public interface AccessRepository {
    Access save(Access access);
    Optional<Access> findById(Long id);
    List<Access> findAll();
    List<Access> findByEmployeeId(String employeeId);
    AccessStatus getAccessStatus(String employeeId);
}
