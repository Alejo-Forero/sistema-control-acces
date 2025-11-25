package com.uptc.report.domain.port.out;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeInfo {
    private String document;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private Boolean status;
}