package org.example.soft.dto.comment;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Getter
@Setter
public class CommentResponse {
    private Long id;
    private Long taskId;
    private Long authorId;
    private String message;
    private Instant createdAt;
}
