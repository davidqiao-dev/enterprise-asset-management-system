package com.qiao.eams.user.dto;

import java.time.LocalDateTime;
import java.util.List;

public record UserDto(
        Long id,
        String username,
        String password,
        String fullName,
        String email,
        boolean enabled,
        String department,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String[] roles
) {
}
