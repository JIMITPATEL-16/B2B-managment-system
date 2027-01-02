package com.B2B_managment_system.B2B_managment_system.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Schema(example = "aarav@acme.com")
        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        String email,

        @Schema(example = "StrongPass@123")
        @NotBlank(message = "Password is required")
        String password
) {
}
