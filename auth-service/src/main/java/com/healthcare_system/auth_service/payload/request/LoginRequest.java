package com.healthcare_system.auth_service.payload.request;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

public record LoginRequest(
        @NotBlank(message = "Username must not be blank.")
        String username,

        @NotBlank(message = "Password must not be blank.")
        String password
) {}
