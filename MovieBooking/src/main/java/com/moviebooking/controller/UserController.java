package com.moviebooking.controller;

import com.moviebooking.dto.RegisterRequest;
import com.moviebooking.dto.RegisterResponse;
import com.moviebooking.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final com.moviebooking.repository.UserRepository users;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;
    private final com.moviebooking.service.JwtService jwtService;

    public UserController(UserService userService,
                          com.moviebooking.repository.UserRepository users,
                          org.springframework.security.crypto.password.PasswordEncoder passwordEncoder,
                          com.moviebooking.service.JwtService jwtService) {
        this.userService = userService;
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public java.util.Map<String, String> login(@Valid @RequestBody com.moviebooking.dto.LoginRequest request) {
        var user = users.findByEmailIgnoreCase(request.email().trim().toLowerCase())
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        return java.util.Map.of("token", jwtService.generateToken(user.getEmail()), "email", user.getEmail());
    }
}
