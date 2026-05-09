//package com.example.LogiTrack3.controller;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/test")
//public class TestController {
//
//    private final PasswordEncoder passwordEncoder;
//
//    // ✅ Check password match
//    @GetMapping("/check")
//    public String checkPassword() {
//
//        String rawPassword = "admin123";
//
//        String storedHash =
//                "$2a$10$Zmx9VZIRw9ydR.lHeSJ/SuimR/RdMtJwKalfRN6o9MJdS3gYI9hpS";
//
//        boolean matches =
//                passwordEncoder.matches(rawPassword, storedHash);
//
//        return "Password match = " + matches;
//    }
//
//    // ✅ Generate NEW BCrypt password
//    @GetMapping("/encode")
//    public String encodePassword() {
//        return passwordEncoder.encode("admin123");
//    }
//}
