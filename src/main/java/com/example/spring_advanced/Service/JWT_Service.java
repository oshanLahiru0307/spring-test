package com.example.spring_advanced.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Service
public class JWT_Service {

    private final SecretKey secretKey;

    public JWT_Service(@Value("${jwt.secret}") String secret) {
        // For HS256 the key must be at least 256 bits (32 bytes) long.
        // Make sure the value in application.properties is a long, random string.
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String getToken(Map<String, Object> claim, String username) {
        return Jwts.builder()
                .claims(claim)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hour expiration
                .signWith(secretKey)
                .compact();

    }

    public String getUserFromToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean isTokenValid(String token, String username) {
        try {
            String tokenUsername = getUserFromToken(token);
            return tokenUsername.equals(username);
        } catch (Exception e) {
            return false;
        }
    }

}
