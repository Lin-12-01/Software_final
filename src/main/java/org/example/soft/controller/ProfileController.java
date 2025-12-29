package org.example.soft.controller;

import org.example.soft.dto.user.ChangePasswordRequest;
import org.example.soft.dto.user.UserResponse;
import org.example.soft.dto.user.UserUpdateProfileRequest;
import org.example.soft.mapper.UserMapper;
import org.example.soft.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public UserResponse me(Authentication auth) {
        return userMapper.toResponse(userService.getByEmail(auth.getName()));
    }

    @PutMapping
    public UserResponse update(Authentication auth, @Valid @RequestBody UserUpdateProfileRequest req) {
        return userMapper.toResponse(userService.updateProfile(auth.getName(), req));
    }

    @PutMapping("/password")
    public void changePassword(Authentication auth, @Valid @RequestBody ChangePasswordRequest req) {
        userService.changePassword(auth.getName(), req);
    }
}
