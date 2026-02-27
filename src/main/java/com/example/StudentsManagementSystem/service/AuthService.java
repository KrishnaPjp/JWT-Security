package com.example.StudentsManagementSystem.service;

import com.example.StudentsManagementSystem.dto.LoginRequest;
import com.example.StudentsManagementSystem.dto.RegisterRequest;
import com.example.StudentsManagementSystem.entity.Users;
import com.example.StudentsManagementSystem.exception.ErrorMessage;
import com.example.StudentsManagementSystem.exception.ResourceNotFoundException;
import com.example.StudentsManagementSystem.repository.UserRepository;
import com.example.StudentsManagementSystem.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository repository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager manager, JwtService jwtService,PasswordEncoder encoder) {
        this.manager = manager;
        this.jwtService = jwtService;
        this.encoder=encoder;
    }

    public String login(LoginRequest request) {
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword())
        );

        Users user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessage.USER_NOT_FOUND));

        return jwtService.generateToken(
                user.getUsername(),
                user.getRole().name()
        );
    }

    public String register(RegisterRequest request) {

        if (repository.findByUsername(request.getUsername()).isPresent()) {
            throw new ResourceNotFoundException(ErrorMessage.USER_ALREADY_EXISTS);
        }

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        repository.save(user);

        return "User Registered Successfully";
    }
}
