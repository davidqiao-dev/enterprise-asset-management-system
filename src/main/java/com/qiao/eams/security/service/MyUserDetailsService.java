package com.qiao.eams.security.service;

import com.qiao.eams.user.entity.UserEntity;
import com.qiao.eams.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService
        implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String username) {
        UserEntity userEntity = userRepository.findByUsernameWithRoles(username)
                .orElseThrow(
                        () -> new UsernameNotFoundException(username)
                );


        List<String> roles = userEntity
                .getUserRoles()
                .stream()
                .map(
                        userRole ->
                                userRole
                                        .getRole()
                                        .getName()
                ).toList();

        return User.withUsername(username)
                .password(userEntity.getPassword())
                .roles(roles.toArray(new String[0]))
                .build()
                ;
    }
}
