package com.example.demospringsecurity.dto;

public record LoginRequest(
        String email,
        String password
) {}