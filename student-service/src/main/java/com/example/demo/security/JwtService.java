package com.example.demo.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;
@Service
public class JwtService {
    private static final String SECRET =
            "mysecretkeymysecretkeymysecretkey123";

    public String generateToken(String username) {

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60
                        )
                )
                .signWith(
                        io.jsonwebtoken.security.Keys
                                .hmacShaKeyFor(
                                        SECRET.getBytes()
                                )
                )
                .compact();
    }
}
