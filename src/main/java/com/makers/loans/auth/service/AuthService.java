package com.makers.loans.auth.service;

import com.makers.loans.auth.dto.AuthResponse;
import com.makers.loans.auth.dto.LoginRequest;
import com.makers.loans.auth.exception.AuthException;
import com.makers.loans.user.model.User;
import com.makers.loans.user.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(
        AuthService.class
    );

    private final UserService userService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
        UserService userService,
        JwtService jwtService,
        PasswordEncoder passwordEncoder
    ) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse login(LoginRequest request) {
        log.info("Iniciando sesión para usuario: {}", request.username());

        User user = userService.findByUsername(request.username());
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new AuthException("Credenciales inválidas");
        }

        log.info("Generando token para usuario: {}", user.getUsername());
        String token = jwtService.generateToken(user);
        log.info(
            "Generando refresh token para usuario: {}",
            user.getUsername()
        );
        String refreshToken = jwtService.generateRefreshToken(user);
        return new AuthResponse(
            user.getId(),
            user.getRole().getName(),
            user.getUsername(),
            user.getEmail(),
            token,
            refreshToken
        );
    }
}
