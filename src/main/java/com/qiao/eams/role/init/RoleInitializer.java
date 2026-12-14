package com.qiao.eams.role.init;

import com.qiao.eams.role.RoleEntity;
import com.qiao.eams.role.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class RoleInitializer {
    private final RoleRepository repository;

    @PostConstruct
    void init() {
        log.info("init RoleInitializer");

        initRoles();
    }

    private void initRoles() {
        List<String> roles = List.of("ADMIN", "USER");

        roles.forEach(this::initRole);


    }

    private void initRole(String role) {
        if (!repository.existsByName(role)) {
            repository.save(
                    RoleEntity.builder()
                            .name(role)
                            .build()
            );
        }
    }
}
