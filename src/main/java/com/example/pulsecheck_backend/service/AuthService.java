package com.example.pulsecheck_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.pulsecheck_backend.dto.LoginRequest;
import com.example.pulsecheck_backend.dto.LoginResponse;
import com.example.pulsecheck_backend.dto.RegisterRequest;
import com.example.pulsecheck_backend.dto.RegisterResponse;

import java.util.List;

public interface AuthService {

    RegisterResponse register(RegisterRequest request); // returns a registered user

    String generateToken(String email); // returns a signed JWT string

    LoginResponse login(LoginRequest request); // logins a user and returns a signed JWT string

    String validateToken(String token); //returns true/false to check a valid/invalid JWT token for api requests after login

}