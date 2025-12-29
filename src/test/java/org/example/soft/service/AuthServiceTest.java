package org.example.soft.service;

import org.example.soft.dto.user.RegisterRequest;
import org.example.soft.entity.Role;
import org.example.soft.repository.AppUserRepository;
import org.example.soft.repository.RoleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @Test
    void register_savesUser() {
        AppUserRepository userRepo = mock(AppUserRepository.class);
        RoleRepository roleRepo = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);

        when(roleRepo.findByName("USER")).thenReturn(Optional.of(Role.builder().id(2L).name("USER").build()));
        when(encoder.encode("Pass12345")).thenReturn("ENC");

        AuthService service = new AuthService(userRepo, roleRepo, encoder);

        RegisterRequest req = new RegisterRequest();
        req.setEmail("student@uni.kz");
        req.setPassword("Pass12345");
        req.setFullName("Student User");

        service.register(req);

        verify(userRepo, times(1)).save(any());
    }
}
