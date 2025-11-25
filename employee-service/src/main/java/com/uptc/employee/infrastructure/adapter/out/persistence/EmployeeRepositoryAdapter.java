package com.uptc.employee.infrastructure.adapter.out.persistence;

import com.uptc.employee.domain.model.*;
import com.uptc.employee.domain.port.out.EmployeeRepository;
import com.uptc.employee.infrastructure.adapter.out.persistence.document.EmployeeDocument;
import com.uptc.employee.infrastructure.adapter.out.persistence.mongodb.EmployeeMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EmployeeRepositoryAdapter implements EmployeeRepository {

    private final EmployeeMongoRepository mongoRepository;

    @Override
    public Employee save(Employee employee) {
        EmployeeDocument document = toDocument(employee);
        EmployeeDocument savedDocument = mongoRepository.save(document);
        return toDomain(savedDocument);
    }

    @Override
    public Optional<Employee> findByDocument(String document) {
        return mongoRepository.findByDocument(document)
                .map(this::toDomain);
    }

    @Override
    public List<Employee> findAll() {
        return mongoRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByDocument(String document) {
        return mongoRepository.existsByDocument(document);
    }

    @Override
    public void delete(String document) {
        mongoRepository.deleteByDocument(document);
    }

    private EmployeeDocument toDocument(Employee employee) {
        EmployeeDocument doc = new EmployeeDocument();
        doc.setDocument(employee.getDocument().getValue());
        doc.setFirstname(employee.getFirstname());
        doc.setLastname(employee.getLastname());
        doc.setEmail(employee.getEmail().getValue());
        doc.setPhone(employee.getPhone().getValue());
        doc.setStatus(employee.isStatus());
        doc.setCreatedAt(employee.getCreatedAt());
        doc.setUpdatedAt(employee.getUpdatedAt());
        return doc;
    }

    private Employee toDomain(EmployeeDocument doc) {
        String sanitizedDocument = doc.getDocument() != null
                ? doc.getDocument().trim()
                : "";

        return Employee.builder()
                .document(new Document(sanitizedDocument))
                .firstname(doc.getFirstname())
                .lastname(doc.getLastname())
                .email(new Email(doc.getEmail()))
                .phone(new PhoneNumber(doc.getPhone()))
                .status(doc.getStatus())
                .createdAt(doc.getCreatedAt())
                .updatedAt(doc.getUpdatedAt())
                .build();
    }
}