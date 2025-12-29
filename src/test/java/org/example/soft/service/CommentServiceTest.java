package org.example.soft.service;

import org.example.soft.dto.comment.CommentRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Project;
import org.example.soft.entity.Task;
import org.example.soft.entity.TaskComment;
import org.example.soft.repository.TaskCommentRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CommentServiceTest {

    @Test
    void add_savesComment() {
        TaskCommentRepository repo = mock(TaskCommentRepository.class);
        TaskService taskService = mock(TaskService.class);
        UserService userService = mock(UserService.class);

        AppUser author = AppUser.builder().id(1L).email("a@a.com").fullName("A").blocked(false).build();
        Project pr = Project.builder().id(2L).title("P").owner(author).build();
        Task task = Task.builder().id(3L).project(pr).title("T").status(Task.Status.TODO).build();

        when(userService.getByEmail("a@a.com")).thenReturn(author);
        when(taskService.getById(3L)).thenReturn(task);

        when(repo.save(any())).thenAnswer(inv -> {
            TaskComment c = inv.getArgument(0);
            c.setId(9L);
            return c;
        });

        CommentService service = new CommentService(repo, taskService, userService);

        CommentRequest req = new CommentRequest();
        req.setMessage("Approved");

        TaskComment saved = service.add("a@a.com", 3L, req);
        assertEquals(9L, saved.getId());
        assertEquals("Approved", saved.getMessage());
    }
}
