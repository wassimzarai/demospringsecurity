package com.example.demospringsecurity.dto;

import com.example.demospringsecurity.domain.Role;

public record RegisterRequest(
        String fullName,
        String email,
        String password,
        Role role
) {}