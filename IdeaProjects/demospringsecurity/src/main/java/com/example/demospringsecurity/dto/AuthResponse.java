package com.example.demospringsecurity.dto;


public record AuthResponse(
        String token,
        String email,
        String role
) {}