package com.uptc.employee.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeactivateEmployeeRequest {
    @NotBlank(message = "Document is required")
    private String document;
}