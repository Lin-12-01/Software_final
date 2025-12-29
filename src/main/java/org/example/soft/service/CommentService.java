package org.example.soft.service;

import org.example.soft.dto.comment.CommentRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Task;
import org.example.soft.entity.TaskComment;
import org.example.soft.repository.TaskCommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final TaskCommentRepository commentRepository;
    private final TaskService taskService;
    private final UserService userService;

    public TaskComment add(String currentEmail, Long taskId, CommentRequest req) {
        AppUser author = userService.getByEmail(currentEmail);
        Task task = taskService.getById(taskId);

        TaskComment c = TaskComment.builder()
                .task(task)
                .author(author)
                .message(req.getMessage())
                .createdAt(Instant.now())
                .build();

        return commentRepository.save(c);
    }

    public List<TaskComment> list(Long taskId) {
        return commentRepository.findAllByTaskId(taskId);
    }

    public void delete(Long id) {
        commentRepository.deleteById(id);
    }
}
