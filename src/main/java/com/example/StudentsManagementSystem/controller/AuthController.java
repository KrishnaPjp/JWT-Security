package com.example.StudentsManagementSystem.controller;

import com.example.StudentsManagementSystem.dto.LoginRequest;
import com.example.StudentsManagementSystem.dto.LoginResponse;
import com.example.StudentsManagementSystem.dto.RegisterRequest;
import com.example.StudentsManagementSystem.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        String token = service.login(request);
        return new LoginResponse(token);
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }
}
