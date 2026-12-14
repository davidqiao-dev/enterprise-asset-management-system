package com.qiao.eams.user.init;

import com.qiao.eams.user.entity.UserEntity;
import com.qiao.eams.user.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserInitializer {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    @PostConstruct
    @Transactional
    void init() {
        log.info("init UserInitializer");
        UserEntity admin = initAdmin();
        UserEntity user = initUser();

    }

    private UserEntity initAdmin() {
        return userRepository
                .findByUsername("admin")
                .orElseGet(
                        () -> userRepository.save(
                                UserEntity.builder()
                                        .username("admin")
                                        .password(
                                                passwordEncoder
                                                        .encode(
                                                                "password"
                                                        )
                                        )
                                        .email("admin@example.com")
                                        .fullName("administrator")
                                        .enabled(true)
                                        .build()
                        )

                );


    }

    private UserEntity initUser() {
        return
                userRepository.findByUsername("user")
                        .orElseGet(
                                () -> userRepository.save(
                                        UserEntity.builder()
                                                .username("user")
                                                .password(
                                                        passwordEncoder.encode(
                                                                "password")
                                                )
                                                .email("user@example.com")
                                                .fullName("normal user")
                                                .enabled(true)
                                                .build()
                                )
                        );
    }
}
