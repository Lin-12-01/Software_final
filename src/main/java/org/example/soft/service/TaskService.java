package org.example.soft.service;

import org.example.soft.dto.task.TaskRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Project;
import org.example.soft.entity.Task;
import org.example.soft.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectService projectService;
    private final UserService userService;

    public Task getById(Long id) {
        return taskRepository.findById(id).get();
    }

    public Task create(Long projectId, TaskRequest req) {
        Project project = projectService.getById(projectId);

        AppUser assignee = null;
        if (req.getAssigneeId() != null) {
            assignee = userService.getById(req.getAssigneeId());
        }

        Task task = Task.builder()
                .project(project)
                .assignee(assignee)
                .title(req.getTitle())
                .details(req.getDetails())
                .status(parseStatus(req.getStatus()))
                .createdAt(Instant.now())
                .build();

        return taskRepository.save(task);
    }

    public List<Task> listByProject(Long projectId) {
        return taskRepository.findAllByProjectId(projectId);
    }

    public Task update(Long taskId, TaskRequest req) {
        Task t = getById(taskId);
        t.setTitle(req.getTitle());
        t.setDetails(req.getDetails());
        t.setStatus(parseStatus(req.getStatus()));

        if (req.getAssigneeId() != null) {
            t.setAssignee(userService.getById(req.getAssigneeId()));
        } else {
            t.setAssignee(null);
        }

        return taskRepository.save(t);
    }

    public void delete(Long taskId) {
        taskRepository.deleteById(taskId);
    }

    private Task.Status parseStatus(String s) {
        if (s == null || s.isBlank()) return Task.Status.TODO;
        return Task.Status.valueOf(s);
    }
}
