package com.bridgelabz.hospitalmanagement.service;

import com.bridgelabz.hospitalmanagement.dto.AuthRequest;
import com.bridgelabz.hospitalmanagement.dto.AuthResponse;
import com.bridgelabz.hospitalmanagement.entity.Role;
import com.bridgelabz.hospitalmanagement.entity.User;
import com.bridgelabz.hospitalmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.bridgelabz.hospitalmanagement.service.JwtService;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public String register(AuthRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(Role.ADMIN);

        userRepository.save(user);
        return "User registered successfully";
    }

    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token, "Login successful");
    }
}