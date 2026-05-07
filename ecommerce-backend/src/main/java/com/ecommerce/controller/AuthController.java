package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.RegisterRequest;
import com.ecommerce.model.User;
import com.ecommerce.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // REGISTER API
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(
            @RequestBody RegisterRequest request) {

        return ResponseEntity.ok(
                authService.registerUser(request));
    }

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
            @RequestBody LoginRequest request) {

        String response =
                authService.loginUser(request);

        return ResponseEntity.ok(response);
    }
}