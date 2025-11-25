package com.uptc.access.domain.port.in;

import com.uptc.access.domain.model.Access;

public interface RegisterCheckOutUseCase {
    Access registerCheckOut(String employeeId);
}