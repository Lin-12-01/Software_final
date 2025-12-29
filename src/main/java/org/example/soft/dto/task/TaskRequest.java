package org.example.soft.dto.task;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequest {
    private String title;
    private String details;
    private String status;
    private Long assigneeId;
}
