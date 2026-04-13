package com.datta.controller;

import com.datta.payload.dto.LoginDTO;
import com.datta.payload.dto.SignupDTO;
import com.datta.payload.response.AuthResponse;
import com.datta.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUp(
            @RequestBody SignupDTO req
    ) throws Exception {
        AuthResponse res = authService.signup(req);
        return ResponseEntity.ok(res);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginDTO req
    ) throws Exception {
        String loginId = req.getUsername() != null ? req.getUsername() : req.getEmail();
        AuthResponse res = authService.login(loginId, req.getPassword());
        return ResponseEntity.ok(res);

    }

    @GetMapping("/access-token/refresh-token/{refreshToken}")
    public ResponseEntity<AuthResponse> getAccessToken(
            @PathVariable String refreshToken
    ) throws Exception {
        AuthResponse res = authService.getAccessTokenFromRefreshToken(refreshToken);
        return ResponseEntity.ok(res);

    }

}
