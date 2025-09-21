package com.contractEmployee.contractEmployee.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthResponse {
    private String accessToken;
    private String refreshToken; // optional
    private String tokenType; // "Bearer"
    private long expiresIn;    // seconds
    private String username;
    private String role;
}