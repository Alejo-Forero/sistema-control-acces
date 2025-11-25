package com.uptc.employee.domain.port.in;

import com.uptc.employee.domain.model.Employee;

public interface UpdateEmployeeUseCase {
    Employee updateEmployee(String document, String firstname, String lastname,
                            String email, String phone, boolean status);
}