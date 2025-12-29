package org.example.soft.mapper;

import org.example.soft.dto.user.UserResponse;
import org.example.soft.entity.AppUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", expression = "java(mapRoles(user))")
    UserResponse toResponse(AppUser user);

    default Set<String> mapRoles(AppUser user) {
        if (user.getRoles() == null) return Set.of();
        return user.getRoles().stream().map(r -> r.getName()).collect(Collectors.toSet());
    }
}
