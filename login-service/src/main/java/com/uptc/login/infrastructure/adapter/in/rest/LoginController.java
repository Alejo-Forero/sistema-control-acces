package com.uptc.login.infrastructure.adapter.in.rest;

import com.uptc.common.dto.ApiResponse;
import com.uptc.login.application.dto.AuthenticationRequest;
import com.uptc.login.application.dto.AuthenticationResponse;
import com.uptc.login.application.dto.CreateUserRequest;
import com.uptc.login.domain.model.User;
import com.uptc.login.domain.port.in.AuthenticateUserUseCase;
import com.uptc.login.domain.port.in.CreateUserUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
@Tag(name = "Login", description = "Authentication and user management endpoints")
public class LoginController {

    private final CreateUserUseCase createUserUseCase;
    private final AuthenticateUserUseCase authenticateUserUseCase;

    @PostMapping("/createuser")
    @Operation(summary = "Create a new user", description = "Register a new system user (admin only)")
    public ResponseEntity<ApiResponse<User>> createUser(@Valid @RequestBody CreateUserRequest request) {
        log.info("POST /login/createuser - Creating user with ID: {}", request.getUserId());

        User user = createUserUseCase.createUser(request.getUserId(), request.getPassword());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(user, "User created successfully"));
    }

    @PostMapping("/authuser")
    @Operation(summary = "Authenticate user", description = "Authenticate user and return JWT token")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> authenticateUser(
            @Valid @RequestBody AuthenticationRequest request) {
        log.info("POST /login/authuser - Authentication attempt for user ID: {}", request.getUserId());

        String token = authenticateUserUseCase.authenticate(request.getUserId(), request.getPassword());

        AuthenticationResponse response = new AuthenticationResponse(token, 86400000L);

        return ResponseEntity.ok(ApiResponse.success(response, "Authentication successful"));
    }
}