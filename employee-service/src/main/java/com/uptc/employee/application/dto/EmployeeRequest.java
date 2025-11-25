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
public class EmployeeRequest {
    @NotBlank(message = "Document is required")
    @Size(min = 6, max = 15, message = "Document must be between 6 and 15 characters")
    private String document;

    @NotBlank(message = "Firstname is required")
    @Size(max = 100, message = "Firstname must not exceed 100 characters")
    private String firstname;

    @NotBlank(message = "Lastname is required")
    @Size(max = 100, message = "Lastname must not exceed 100 characters")
    private String lastname;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    @Size(min = 7, max = 15, message = "Phone must be between 7 and 15 digits")
    private String phone;

    @NotNull(message = "Status is required")
    private Boolean status;
}
