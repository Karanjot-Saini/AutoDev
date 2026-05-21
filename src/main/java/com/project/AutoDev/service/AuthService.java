package com.project.AutoDev.service;

import com.project.AutoDev.dto.auth.AuthResponse;
import com.project.AutoDev.dto.auth.LoginRequest;
import com.project.AutoDev.dto.auth.SignUpRequest;

public interface AuthService {
    AuthResponse signup(SignUpRequest request);

    AuthResponse login(LoginRequest loginRequest);
}
