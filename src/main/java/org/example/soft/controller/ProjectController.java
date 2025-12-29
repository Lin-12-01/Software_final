package org.example.soft.controller;

import org.example.soft.dto.project.ProjectRequest;
import org.example.soft.dto.project.ProjectResponse;
import org.example.soft.mapper.ProjectMapper;
import org.example.soft.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;
    private final ProjectMapper projectMapper;

    @PostMapping
    public ProjectResponse create(Authentication auth, @Valid @RequestBody ProjectRequest req) {
        return projectMapper.toResponse(projectService.create(auth.getName(), req));
    }

    @GetMapping("/my")
    public List<ProjectResponse> my(Authentication auth) {
        return projectService.my(auth.getName()).stream().map(projectMapper::toResponse).toList();
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public List<ProjectResponse> all() {
        return projectService.all().stream().map(projectMapper::toResponse).toList();
    }

    @PutMapping("/{id}")
    public ProjectResponse update(@PathVariable Long id, @Valid @RequestBody ProjectRequest req) {
        return projectMapper.toResponse(projectService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        projectService.delete(id);
    }
}
