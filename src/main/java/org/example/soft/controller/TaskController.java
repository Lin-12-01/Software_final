package org.example.soft.controller;

import org.example.soft.dto.task.TaskRequest;
import org.example.soft.dto.task.TaskResponse;
import org.example.soft.mapper.TaskMapper;
import org.example.soft.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @PostMapping
    public TaskResponse create(@PathVariable Long projectId, @Valid @RequestBody TaskRequest req) {
        return taskMapper.toResponse(taskService.create(projectId, req));
    }

    @GetMapping
    public List<TaskResponse> list(@PathVariable Long projectId) {
        return taskService.listByProject(projectId).stream().map(taskMapper::toResponse).toList();
    }

    @PutMapping("/{taskId}")
    public TaskResponse update(@PathVariable Long projectId, @PathVariable Long taskId, @Valid @RequestBody TaskRequest req) {
        return taskMapper.toResponse(taskService.update(taskId, req));
    }

    @DeleteMapping("/{taskId}")
    public void delete(@PathVariable Long projectId, @PathVariable Long taskId) {
        taskService.delete(taskId);
    }
}
