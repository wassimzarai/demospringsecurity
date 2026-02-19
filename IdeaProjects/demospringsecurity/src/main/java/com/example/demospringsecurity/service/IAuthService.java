package com.example.demospringsecurity.service;

import com.example.demospringsecurity.domain.User;
import com.example.demospringsecurity.dto.AuthResponse;
import com.example.demospringsecurity.dto.LoginRequest;
import com.example.demospringsecurity.dto.RegisterRequest;

public interface IAuthService {
    User register(RegisterRequest req);
    AuthResponse login(LoginRequest req);
}