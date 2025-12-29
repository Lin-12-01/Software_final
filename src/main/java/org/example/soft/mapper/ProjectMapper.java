package org.example.soft.mapper;

import org.example.soft.dto.project.ProjectResponse;
import org.example.soft.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    @Mapping(target = "ownerId", source = "owner.id")
    ProjectResponse toResponse(Project project);
}
