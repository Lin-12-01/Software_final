package org.example.soft.service;

import org.example.soft.dto.project.ProjectRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Project;
import org.example.soft.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ProjectServiceTest {

    @Test
    void create_savesProject() {
        ProjectRepository repo = mock(ProjectRepository.class);
        UserService userService = mock(UserService.class);

        AppUser owner = AppUser.builder().id(10L).email("o@a.com").fullName("Owner").blocked(false).build();
        when(userService.getByEmail("o@a.com")).thenReturn(owner);

        when(repo.save(any())).thenAnswer(inv -> {
            Project p = inv.getArgument(0);
            p.setId(1L);
            return p;
        });

        ProjectService service = new ProjectService(repo, userService);

        ProjectRequest req = new ProjectRequest();
        req.setTitle("Project");
        req.setDescription("Desc");

        Project saved = service.create("o@a.com", req);
        assertEquals(1L, saved.getId());
        assertEquals(10L, saved.getOwner().getId());
    }

    @Test
    void my_callsRepository() {
        ProjectRepository repo = mock(ProjectRepository.class);
        UserService userService = mock(UserService.class);

        AppUser owner = AppUser.builder().id(5L).email("me@a.com").fullName("Me").blocked(false).build();
        when(userService.getByEmail("me@a.com")).thenReturn(owner);
        when(repo.findAllByOwnerId(5L)).thenReturn(List.of());

        ProjectService service = new ProjectService(repo, userService);
        service.my("me@a.com");

        verify(repo, times(1)).findAllByOwnerId(5L);
    }
}
