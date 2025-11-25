package com.uptc.employee.domain.port.in;

import com.uptc.employee.domain.model.Employee;

public interface CreateEmployeeUseCase {
    Employee createEmployee(String document, String firstname, String lastname,
                            String email, String phone, boolean status);
}

