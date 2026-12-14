package com.qiao.eams.user.service;

import com.qiao.eams.security.auth.dto.RegisterRequest;
import com.qiao.eams.user.dto.UserDto;
import com.qiao.eams.user.entity.UserEntity;
import com.qiao.eams.user.mapper.UserMapper;
import com.qiao.eams.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    private final PasswordEncoder passwordEncoder;

    public UserDto createUser(RegisterRequest request) {

        UserEntity user = UserMapper
                .fromRegister(request);
        user.setPassword(
                passwordEncoder
                        .encode(request.password())
        );
        return UserMapper
                .fromEntity(repository.save(user));
    }

}
