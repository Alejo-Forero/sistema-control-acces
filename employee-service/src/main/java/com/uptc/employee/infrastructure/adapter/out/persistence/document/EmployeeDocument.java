package com.uptc.employee.infrastructure.adapter.out.persistence.document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDocument {
    @Id
    private String document;

    private String firstname;
    private String lastname;

    @Indexed
    private String email;
    private String phone;
    @Indexed
    private Boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}