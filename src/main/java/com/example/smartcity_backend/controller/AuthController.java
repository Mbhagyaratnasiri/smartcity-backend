package com.example.smartcity_backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {

        String username = user.get("username");
        String password = user.get("password");

        Map<String, String> response = new HashMap<>();

        if ("admin".equals(username) && "admin".equals(password)) {
            response.put("role", "admin");
            response.put("name", "Admin");
            response.put("token", "admin-token-123");
        } 
        else if ("user".equals(username) && "user".equals(password)) {
            response.put("role", "user");
            response.put("name", "User");
            response.put("token", "user-token-123");
        } 
        else {
            response.put("error", "Invalid credentials");
        }

        return response;
    }
}