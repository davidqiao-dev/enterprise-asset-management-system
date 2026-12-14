package com.qiao.eams.userrole.init;

import com.qiao.eams.role.RoleEntity;
import com.qiao.eams.role.RoleRepository;
import com.qiao.eams.user.entity.UserEntity;
import com.qiao.eams.user.repository.UserRepository;
import com.qiao.eams.userrole.entity.UserRoleEntity;
import com.qiao.eams.userrole.repository.UserRoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
@DependsOn({"userInitializer", "roleInitializer"})
public class UserRoleInitializer {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    @PostConstruct
    void init() {
        log.info("enter UserRoleInitializer.init()");

        initUserRoles();
    }

    private void initUserRoles() {

        List<Map<String, String>> userRoles = List.of(
                Map.of("user", "admin", "role", "ADMIN"),
                Map.of("user", "user", "role", "USER")
        );

        userRoles.forEach(this::initUserRole);
    }

    private void initUserRole(Map<String, String> userRole) {
        UserEntity user = userRepository
                .findByUsername(userRole.get("user"))
                .orElseThrow(
                        () -> new RuntimeException("user not found!")
                );

        RoleEntity role = roleRepository
                .findByName(userRole.get("role"))
                .orElseThrow(
                        () -> new RuntimeException("role not found")
                );

        Long userId = user.getId();
        Long roleId = role.getId();

        if (!userRoleRepository.existsByUserIdAndRoleId(userId, roleId)) {
            userRoleRepository.save(
                    UserRoleEntity
                            .builder()
                            .user(user)
                            .role(role)
                            .build()
            );
        }
    }
}
