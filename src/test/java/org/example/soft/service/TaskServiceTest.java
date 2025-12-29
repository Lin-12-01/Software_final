package org.example.soft.service;

import org.example.soft.dto.task.TaskRequest;
import org.example.soft.entity.Project;
import org.example.soft.entity.Task;
import org.example.soft.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Test
    void create_savesTask() {
        TaskRepository repo = mock(TaskRepository.class);
        ProjectService projectService = mock(ProjectService.class);
        UserService userService = mock(UserService.class);

        Project p = Project.builder().id(7L).title("P").build();
        when(projectService.getById(7L)).thenReturn(p);

        when(repo.save(any())).thenAnswer(inv -> {
            Task t = inv.getArgument(0);
            t.setId(100L);
            return t;
        });

        TaskService service = new TaskService(repo, projectService, userService);

        TaskRequest req = new TaskRequest();
        req.setTitle("Task");
        req.setDetails("D");
        req.setStatus("TODO");

        Task saved = service.create(7L, req);
        assertEquals(100L, saved.getId());
        assertEquals(Task.Status.TODO, saved.getStatus());
    }
}
