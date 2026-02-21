package com.example.demospringsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demospringsecurity.dto.AuthResponse;
import com.example.demospringsecurity.dto.ForgotPasswordRequest;
import com.example.demospringsecurity.dto.LoginRequest;
import com.example.demospringsecurity.dto.RegisterRequest;
import com.example.demospringsecurity.dto.ResetPasswordRequest;
import com.example.demospringsecurity.service.IAuthService;
import com.example.demospringsecurity.service.PasswordResetService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;
    private final PasswordResetService passwordResetService;

    // POST /auth/register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        var saved = authService.register(req);
        return ResponseEntity.ok("User created: " + saved.getEmail());
    }

    // POST /auth/login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    // POST /auth/forgot-password
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@Valid @RequestBody ForgotPasswordRequest req) {
        passwordResetService.forgotPassword(req);
        return ResponseEntity.ok("Si le compte existe, un email de réinitialisation sera envoyé");
    }

    // POST /auth/reset-password
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@Valid @RequestBody ResetPasswordRequest req) {
        passwordResetService.resetPassword(req);
        return ResponseEntity.ok("Mot de passe réinitialisé avec succès");
    }
}