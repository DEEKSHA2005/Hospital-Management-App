package com.bridgelabz.hospitalmanagement.controller;

import com.bridgelabz.hospitalmanagement.dto.AuthRequest;
import com.bridgelabz.hospitalmanagement.dto.AuthResponse;
import com.bridgelabz.hospitalmanagement.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }
}