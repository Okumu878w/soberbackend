package com.sober.controller;

import com.sober.dto.request.LoginRequest;
import com.sober.dto.request.RegisterRequest;
import com.sober.dto.response.ApiResponse;
import com.sober.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> register(
            @Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Registration successful",
                authService.register(
                        request.getFullName(),
                        request.getEmail(),
                        request.getPassword())));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<?>> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Login successful",
                authService.login(
                        request.getEmail(),
                        request.getPassword())));
    }
}