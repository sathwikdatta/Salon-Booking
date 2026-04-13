package com.datta.payload.response;

import com.datta.domain.UserRole;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt;
    private String refresh_token;
    private String message;
    private String title;
    private UserRole role;


}
