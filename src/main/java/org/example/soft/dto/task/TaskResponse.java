package org.example.soft.dto.task;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Getter
@Setter
public class TaskResponse {
    private Long id;
    private Long projectId;
    private Long assigneeId;
    private String title;
    private String details;
    private String status;
    private Instant createdAt;
}
