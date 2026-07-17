package com.demo.app.service;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
    private static final String JWT_SECRET = "9a8b7c6d5e4f3g2h1i0j9k8l7m6n5o4p";
    public boolean validate(String token) { return token != null && token.contains(JWT_SECRET); }
}