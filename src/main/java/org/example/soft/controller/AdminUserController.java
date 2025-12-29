package org.example.soft.controller;

import org.example.soft.dto.user.UserCreateRequest;
import org.example.soft.dto.user.UserResponse;
import org.example.soft.mapper.UserMapper;
import org.example.soft.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    public UserResponse create(@Valid @RequestBody UserCreateRequest req) {
        return userMapper.toResponse(userService.createByAdmin(req));
    }

    @PutMapping("/{id}/block")
    public void block(@PathVariable Long id) {
        userService.setBlocked(id, true);
    }

    @PutMapping("/{id}/unblock")
    public void unblock(@PathVariable Long id) {
        userService.setBlocked(id, false);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
