package com.qiao.eams.security.auth.controller;

import com.qiao.eams.security.auth.dto.AuthResponse;
import com.qiao.eams.security.auth.dto.LoginRequest;
import com.qiao.eams.security.auth.dto.RegisterRequest;
import com.qiao.eams.security.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        String token = authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new AuthResponse(token)
                );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        String token = authService.login(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new AuthResponse(token)
                );
    }
}
