package com.uptc.employee.domain.port.in;

import com.uptc.employee.domain.model.Employee;

public interface DeactivateEmployeeUseCase {
    Employee deactivateEmployee(String document);
}
