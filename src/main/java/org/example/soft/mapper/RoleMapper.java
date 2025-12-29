package org.example.soft.mapper;

import org.example.soft.dto.role.RoleResponse;
import org.example.soft.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleResponse toResponse(Role role);
}
