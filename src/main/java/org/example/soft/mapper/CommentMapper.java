package org.example.soft.mapper;

import org.example.soft.dto.comment.CommentResponse;
import org.example.soft.entity.TaskComment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    @Mapping(target = "taskId", source = "task.id")
    @Mapping(target = "authorId", source = "author.id")
    CommentResponse toResponse(TaskComment comment);
}
