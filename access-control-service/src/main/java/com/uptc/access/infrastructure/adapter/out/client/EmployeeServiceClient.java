package com.uptc.access.infrastructure.adapter.out.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "employee-service")
public interface EmployeeServiceClient {

    @GetMapping("/employee/findallemployees")
    EmployeeListResponse findAllEmployees();
}