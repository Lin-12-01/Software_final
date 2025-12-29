package org.example.soft.dto.project;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Getter
@Setter
public class ProjectResponse {
    private Long id;
    private String title;
    private String description;
    private Long ownerId;
    private Instant createdAt;
}
