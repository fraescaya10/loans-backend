package com.makers.loans.auth.dto;

public record AuthResponse(
    Long userId,
    String role,
    String username,
    String email,
    String token,
    String refreshToken
) {}
