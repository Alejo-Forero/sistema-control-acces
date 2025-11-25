package com.uptc.employee.infrastructure.adapter.out.persistence.mongodb;

import com.uptc.employee.infrastructure.adapter.out.persistence.document.EmployeeDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeMongoRepository extends MongoRepository<EmployeeDocument, String> {
    Optional<EmployeeDocument> findByDocument(String document);
    boolean existsByDocument(String document);
    void deleteByDocument(String document);
}