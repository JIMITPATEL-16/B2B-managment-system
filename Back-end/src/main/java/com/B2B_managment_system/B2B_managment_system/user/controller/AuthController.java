package com.B2B_managment_system.B2B_managment_system.user.controller;

import com.B2B_managment_system.B2B_managment_system.config.AppUserPrincipal;
import com.B2B_managment_system.B2B_managment_system.config.OpenApiConfig;
import com.B2B_managment_system.B2B_managment_system.user.dto.AuthResponse;
import com.B2B_managment_system.B2B_managment_system.user.dto.LoginRequest;
import com.B2B_managment_system.B2B_managment_system.user.dto.RegisterRequest;
import com.B2B_managment_system.B2B_managment_system.user.dto.UserResponse;
import com.B2B_managment_system.B2B_managment_system.user.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Register, login, and inspect the currently authenticated user")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new buyer, seller, or dual-role user account")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate with email and password to receive a Bearer JWT")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    @Operation(
            summary = "Get the currently authenticated user's profile",
            security = @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH_SCHEME)
    )
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal AppUserPrincipal principal) {
        return ResponseEntity.ok(authService.getCurrentUser(principal));
    }
}
