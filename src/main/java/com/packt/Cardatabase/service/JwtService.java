package com.packt.Cardatabase.service;

import java.util.Date;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

@Service
public class JwtService {

    private static final long EXPIRATION_TIME = 86400000;
    private static final String PREFIX = "Bearer ";

    // Secret key for local laboratory testing
    private final SecretKey key = Jwts.SIG.HS256.key().build();

    // Create JWT
    public String getToken(String username) {

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(
                        System.currentTimeMillis() + EXPIRATION_TIME
                ))
                .signWith(key)
                .compact();
    }

    // Validate token and return username
    public String getAuthUser(String authorizationHeader) {

        if (authorizationHeader == null
                || !authorizationHeader.startsWith(PREFIX)) {
            return null;
        }

        String token = authorizationHeader.substring(PREFIX.length());

        try {
            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();

        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
}