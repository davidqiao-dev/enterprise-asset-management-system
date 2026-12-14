package com.qiao.eams.security.auth.service;

import com.qiao.eams.security.auth.dto.LoginRequest;
import com.qiao.eams.security.auth.dto.RegisterRequest;
import com.qiao.eams.security.service.JwtService;
import com.qiao.eams.user.dto.UserDto;
import com.qiao.eams.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public String register(RegisterRequest request) {

        UserDto user = userService.createUser(request);

        UserDetails userDetails = User
                .withUsername(user.username())
                .password(user.password())
                .roles(user.roles())
                .build();

        return jwtService.generateToken(userDetails);
    }

    public String login(LoginRequest request) {
        UserDetails userDetails = userDetailsService
                .loadUserByUsername(
                        request.username()
                );
        boolean matched = passwordEncoder
                .matches(
                        request.password()
                        , userDetails.getPassword()
                );

        if (matched) {
            return jwtService.generateToken(userDetails);
        }

        throw new BadCredentialsException("Bad credentials");
    }
}
