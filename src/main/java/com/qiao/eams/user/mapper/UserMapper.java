package com.qiao.eams.user.mapper;

import com.qiao.eams.department.entity.DepartmentEntity;
import com.qiao.eams.security.auth.dto.RegisterRequest;
import com.qiao.eams.user.dto.UserDto;
import com.qiao.eams.user.entity.UserEntity;

import java.util.Collections;
import java.util.Optional;

public final class UserMapper {


    public static UserEntity fromRegister(
            RegisterRequest request
    ) {
        return UserEntity.builder()
                .username(request.username())
                .fullName(request.fullName())
                .email(request.email())
                .enabled(true)
                .build()
                ;
    }

    public static UserDto fromEntity(UserEntity user) {
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                user.getFullName(),
                user.getEmail(),
                user.getEnabled(),
                Optional.ofNullable(user.getDepartment())
                        .map(DepartmentEntity::getName)
                        .orElse(null)
                ,
                user.getCreatedAt(),
                user.getUpdatedAt(),
                Optional.ofNullable(user.getUserRoles())
                        .orElse(Collections.emptySet())
                        .stream()
                        .map(
                                userRole ->
                                        userRole.getRole().getName()
                        )
                        .toArray(String[]::new)
        );
    }

    private UserMapper() {
    }
}
