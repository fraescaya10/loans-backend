package com.makers.loans.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank(message = "Username requerido") String username,

    @NotBlank(message = "Password requerido") String password
) {}
