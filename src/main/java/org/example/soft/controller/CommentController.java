package org.example.soft.controller;

import org.example.soft.dto.comment.CommentRequest;
import org.example.soft.dto.comment.CommentResponse;
import org.example.soft.mapper.CommentMapper;
import org.example.soft.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks/{taskId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final CommentMapper commentMapper;

    @PostMapping
    public CommentResponse add(Authentication auth, @PathVariable Long taskId, @Valid @RequestBody CommentRequest req) {
        return commentMapper.toResponse(commentService.add(auth.getName(), taskId, req));
    }

    @GetMapping
    public List<CommentResponse> list(@PathVariable Long taskId) {
        return commentService.list(taskId).stream().map(commentMapper::toResponse).toList();
    }

    @DeleteMapping("/{commentId}")
    public void delete(@PathVariable Long taskId, @PathVariable Long commentId) {
        commentService.delete(commentId);
    }
}
