package org.example.soft.controller;

import org.example.soft.dto.user.RegisterRequest;
import org.example.soft.dto.user.UserResponse;
import org.example.soft.mapper.UserMapper;
import org.example.soft.service.AuthService;
import org.example.soft.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterRequest req) {
        return userMapper.toResponse(authService.register(req));
    }

    @PostMapping("/bootstrap-admin")
    public UserResponse bootstrapAdmin(@Valid @RequestBody RegisterRequest req) {
        return userMapper.toResponse(authService.bootstrapAdmin(req));
    }

    @GetMapping("/login")
    public UserResponse login(Authentication auth) {
        return userMapper.toResponse(userService.getByEmail(auth.getName()));
    }
}
