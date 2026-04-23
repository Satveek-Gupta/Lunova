package com.lunova.app.models;

public class AuthResponse {
    private String status;
    private String message;
    private String token; // Explicitly maps against root JSON "token" property
    
    public String getToken() { return token; }
    public String getMessage() { return message; }
}
