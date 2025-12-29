package org.example.soft.service;

import org.example.soft.dto.user.ChangePasswordRequest;
import org.example.soft.dto.user.UserCreateRequest;
import org.example.soft.dto.user.UserUpdateProfileRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Role;
import org.example.soft.repository.AppUserRepository;
import org.example.soft.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final AppUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUser getByEmail(String email) {
        return userRepository.findByEmail(email).get();
    }

    public AppUser getById(Long id) {
        return userRepository.findById(id).get();
    }

    public AppUser updateProfile(String currentEmail, UserUpdateProfileRequest req) {
        AppUser user = getByEmail(currentEmail);
        user.setFullName(req.getFullName());
        return userRepository.save(user);
    }

    public void changePassword(String currentEmail, ChangePasswordRequest req) {
        AppUser user = getByEmail(currentEmail);
        user.setPassword(passwordEncoder.encode(req.getNewPassword()));
        userRepository.save(user);
    }

    public AppUser createByAdmin(UserCreateRequest req) {
        Set<Role> roles = new HashSet<>();
        if (req.getRoles() == null || req.getRoles().isEmpty()) {
            roles.add(roleRepository.findByName("USER").get());
        } else {
            for (String r : req.getRoles()) {
                roles.add(roleRepository.findByName(r).get());
            }
        }

        AppUser user = AppUser.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .blocked(false)
                .roles(roles)
                .build();

        return userRepository.save(user);
    }

    public void setBlocked(Long userId, boolean blocked) {
        AppUser user = getById(userId);
        user.setBlocked(blocked);
        userRepository.save(user);
    }

    public void delete(Long userId) {
        userRepository.deleteById(userId);
    }
}
