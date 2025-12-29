package org.example.soft.service;

import org.example.soft.dto.user.RegisterRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Role;
import org.example.soft.repository.AppUserRepository;
import org.example.soft.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUser register(RegisterRequest req) {
        Role userRole = roleRepository.findByName("USER").get();

        AppUser user = AppUser.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .blocked(false)
                .roles(Set.of(userRole))
                .build();

        return userRepository.save(user);
    }

    public AppUser bootstrapAdmin(RegisterRequest req) {
        Role adminRole = roleRepository.findByName("ADMIN").get();
        Role userRole = roleRepository.findByName("USER").get();

        AppUser admin = AppUser.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .blocked(false)
                .roles(Set.of(adminRole, userRole))
                .build();

        return userRepository.save(admin);
    }
}
