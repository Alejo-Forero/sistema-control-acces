package com.uptc.access.infrastructure.adapter.in.rest;

import com.uptc.access.domain.exception.EmployeeAlreadyInsideException;
import com.uptc.access.domain.exception.EmployeeAlreadyLeftException;
import com.uptc.access.domain.exception.EmployeeNotActiveException;
import com.uptc.access.domain.exception.EmployeeNotFoundException;
import com.uptc.common.dto.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeAlreadyInsideException.class)
    public ResponseEntity<ApiResponse<Void>> handleEmployeeAlreadyInside(EmployeeAlreadyInsideException ex) {
        log.warn("Employee already inside: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(EmployeeAlreadyLeftException.class)
    public ResponseEntity<ApiResponse<Void>> handleEmployeeAlreadyLeft(EmployeeAlreadyLeftException ex) {
        log.warn("Employee already left: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleEmployeeNotFound(EmployeeNotFoundException ex) {
        log.warn("Employee not found: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(EmployeeNotActiveException.class)
    public ResponseEntity<ApiResponse<Void>> handleEmployeeNotActive(EmployeeNotActiveException ex) {
        log.warn("Employee not active: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception ex) {
        log.error("Internal error", ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error interno del servidor: " + ex.getMessage()));
    }
}