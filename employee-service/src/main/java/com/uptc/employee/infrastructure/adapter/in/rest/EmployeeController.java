package com.uptc.employee.infrastructure.adapter.in.rest;

import com.uptc.common.dto.ApiResponse;
import com.uptc.employee.application.dto.DeactivateEmployeeRequest;
import com.uptc.employee.application.dto.EmployeeRequest;
import com.uptc.employee.application.dto.EmployeeResponse;
import com.uptc.employee.application.dto.EmployeeUpdateRequest;
import com.uptc.employee.domain.model.Employee;
import com.uptc.employee.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
@Tag(name = "Employee", description = "Employee management endpoints")
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;
    private final UpdateEmployeeUseCase updateEmployeeUseCase;
    private final FindAllEmployeesUseCase findAllEmployeesUseCase;
    private final DeactivateEmployeeUseCase deactivateEmployeeUseCase;

    @PostMapping("/createemployee")
    @Operation(summary = "Create employee", description = "Register a new employee in the system")
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(
            @Valid @RequestBody EmployeeRequest request) {
        log.info("POST /employee/createemployee - Creating employee with document: {}", request.getDocument());

        Employee employee = createEmployeeUseCase.createEmployee(
                request.getDocument(),
                request.getFirstname(),
                request.getLastname(),
                request.getEmail(),
                request.getPhone(),
                request.getStatus()
        );

        EmployeeResponse response = toResponse(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Employee created successfully"));
    }

    @PutMapping("/updateemployee")
    @Operation(summary = "Update employee", description = "Update employee information (document cannot be changed)")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @Valid @RequestBody EmployeeUpdateRequest request) {
        log.info("PUT /employee/updateemployee - Updating employee with document: {}", request.getDocument());

        Employee employee = updateEmployeeUseCase.updateEmployee(
                request.getDocument(),
                request.getFirstname(),
                request.getLastname(),
                request.getEmail(),
                request.getPhone(),
                request.getStatus()
        );

        EmployeeResponse response = toResponse(employee);
        return ResponseEntity.ok(ApiResponse.success(response, "Employee updated successfully"));
    }

    @GetMapping("/findallemployees")
    @Operation(summary = "Find all employees", description = "Get all employees regardless of status")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> findAllEmployees() {
        log.info("GET /employee/findallemployees - Finding all employees");

        List<Employee> employees = findAllEmployeesUseCase.findAll();
        List<EmployeeResponse> responses = employees.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses, "Employees retrieved successfully"));
    }

    @PutMapping("/disableemployee")
    @Operation(summary = "Deactivate employee", description = "Change employee status from active to inactive")
    public ResponseEntity<ApiResponse<EmployeeResponse>> disableEmployee(
            @Valid @RequestBody DeactivateEmployeeRequest request) {
        log.info("PUT /employee/disableemployee - Deactivating employee with document: {}", request.getDocument());

        Employee employee = deactivateEmployeeUseCase.deactivateEmployee(request.getDocument());

        EmployeeResponse response = toResponse(employee);
        return ResponseEntity.ok(ApiResponse.success(response, "Employee deactivated successfully"));
    }

    private EmployeeResponse toResponse(Employee employee) {
        return EmployeeResponse.builder()
                .document(employee.getDocument().getValue())
                .firstname(employee.getFirstname())
                .lastname(employee.getLastname())
                .email(employee.getEmail().getValue())
                .phone(employee.getPhone().getValue())
                .status(employee.isStatus())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }
}
