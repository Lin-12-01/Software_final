package org.example.soft.mapper;

import org.example.soft.dto.task.TaskResponse;
import org.example.soft.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    @Mapping(target = "projectId", source = "project.id")
    @Mapping(target = "assigneeId", expression = "java(task.getAssignee() == null ? null : task.getAssignee().getId())")
    @Mapping(target = "status", expression = "java(task.getStatus().name())")
    TaskResponse toResponse(Task task);
}
