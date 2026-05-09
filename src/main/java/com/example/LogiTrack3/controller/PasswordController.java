package com.example.LogiTrack3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PasswordController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/api/auth/encode")
    public String encodePassword() {
        return passwordEncoder.encode("admin123");
    }
}
