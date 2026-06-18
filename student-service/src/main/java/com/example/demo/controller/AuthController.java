package com.example.demo.controller;

import com.example.demo.model.LoginRequest;
import com.example.demo.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
public class AuthController {
    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // ⚠️ TEMP CHECK (later use DB)
        if ("admin".equals(username) && "1234".equals(password)) {
            return jwtService.generateToken(username);
        }

        return "Invalid credentials";
    }
}
