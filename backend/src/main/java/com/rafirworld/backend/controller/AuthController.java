package com.rafirworld.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rafirworld.backend.dto.auth.AuthResponseDTO;
import com.rafirworld.backend.dto.auth.LoginRequestDTO;
import com.rafirworld.backend.dto.auth.RegisterRequestDTO;
import com.rafirworld.backend.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponseDTO register(
            @RequestBody RegisterRequestDTO request
    ) {
        return authService.register(request);
    }

@PostMapping("/login")
public AuthResponseDTO login(
        @RequestBody LoginRequestDTO request
) {
    return authService.login(request);
}
}