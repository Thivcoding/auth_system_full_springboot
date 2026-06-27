package org.hokvanthiv.auth_system_full_springboot.mapper;

import org.hokvanthiv.auth_system_full_springboot.dto.request.RegisterRequest;
import org.hokvanthiv.auth_system_full_springboot.dto.response.UserResponse;
import org.hokvanthiv.auth_system_full_springboot.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // DTO → ENTITY
    @Mapping(target = "id", ignore = true)

    // remove constant (will fix below in service)
    @Mapping(target = "role", ignore = true)

    @Mapping(target = "enabled", ignore = true)

    @Mapping(target = "password", ignore = true)
    User toEntity(RegisterRequest request);

    // ENTITY → RESPONSE
    UserResponse toResponse(User user);
}