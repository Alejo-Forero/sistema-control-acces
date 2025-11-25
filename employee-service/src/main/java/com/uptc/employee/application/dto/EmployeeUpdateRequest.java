package com.uptc.employee.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeUpdateRequest {
    @NotBlank(message = "Document is required")
    private String document;

    @NotBlank(message = "Firstname is required")
    @Size(max = 100)
    private String firstname;

    @NotBlank(message = "Lastname is required")
    @Size(max = 100)
    private String lastname;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    @Size(min = 7, max = 15)
    private String phone;

    @NotNull(message = "Status is required")
    private Boolean status;
}