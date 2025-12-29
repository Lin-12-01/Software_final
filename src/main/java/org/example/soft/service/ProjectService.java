package org.example.soft.service;

import org.example.soft.dto.project.ProjectRequest;
import org.example.soft.entity.AppUser;
import org.example.soft.entity.Project;
import org.example.soft.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserService userService;

    public Project getById(Long id) {
        return projectRepository.findById(id).get();
    }

    public Project create(String currentEmail, ProjectRequest req) {
        AppUser owner = userService.getByEmail(currentEmail);

        Project p = Project.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .owner(owner)
                .createdAt(Instant.now())
                .build();

        return projectRepository.save(p);
    }

    public List<Project> my(String currentEmail) {
        AppUser owner = userService.getByEmail(currentEmail);
        return projectRepository.findAllByOwnerId(owner.getId());
    }

    public List<Project> all() {
        return projectRepository.findAll();
    }

    public Project update(Long id, ProjectRequest req) {
        Project p = getById(id);
        p.setTitle(req.getTitle());
        p.setDescription(req.getDescription());
        return projectRepository.save(p);
    }

    public void delete(Long id) {
        projectRepository.deleteById(id);
    }
}
