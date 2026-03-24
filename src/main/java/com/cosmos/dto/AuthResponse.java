package com.cosmos.dto;

public class AuthResponse {
    public String token;
    public String username;
    public String role;
    public Long userId;

    public AuthResponse(String token, String username, String role, Long userId) {
        this.token = token;
        this.username = username;
        this.role = role;
        this.userId = userId;
    }
}
