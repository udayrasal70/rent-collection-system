package com.rentbackend.rent_collection_backend.controller;

import com.rentbackend.rent_collection_backend.dto.LoginRequest;
import com.rentbackend.rent_collection_backend.dto.RegisterRequest;
import com.rentbackend.rent_collection_backend.entity.User;
import com.rentbackend.rent_collection_backend.enums.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.rentbackend.rent_collection_backend.repository.UserRepository;
import com.rentbackend.rent_collection_backend.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepository;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    // 🔐 REGISTER API
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        // Check if user already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        // 🔐 Encode password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 🎯 Set role
        user.setRole(Roles.valueOf(request.getRole().toUpperCase()));

        userRepository.save(user);

        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
      System.out.println("in login controller");
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        return jwtUtil.generateToken(request.getEmail());
    }
}
