package com.example.LogiTrack3.controller;

import com.example.LogiTrack3.dto.AuthRequest;
import com.example.LogiTrack3.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest request) {

        // 1. Authenticate (Checks DB and Password)
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2. Extract the Role from the authenticated user
        // This ensures the frontend gets "ROLE_ADMIN", "ROLE_DRIVER", etc.
        String role = authentication.getAuthorities().iterator().next().getAuthority();

        // 3. Generate Token
        String token = jwtUtil.generateToken(request.getUsername());

        // 4. Return as JSON - This sends all 3 required pieces of data to React
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("username", request.getUsername());
        response.put("role", role);

        return response;
    }
}