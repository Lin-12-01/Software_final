package org.example.soft.service;

import org.example.soft.dto.user.UserUpdateProfileRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.repository.AppUserRepository;
import org.example.soft.repository.RoleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Test
    void updateProfile_updatesName() {
        AppUserRepository userRepo = mock(AppUserRepository.class);
        RoleRepository roleRepo = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);

        AppUser u = AppUser.builder().id(1L).email("a@a.com").fullName("Old").password("p").blocked(false).build();
        when(userRepo.findByEmail("a@a.com")).thenReturn(Optional.of(u));
        when(userRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        UserService service = new UserService(userRepo, roleRepo, encoder);

        UserUpdateProfileRequest req = new UserUpdateProfileRequest();
        req.setFullName("New");

        AppUser updated = service.updateProfile("a@a.com", req);
        assertEquals("New", updated.getFullName());
    }
}
