package com.ftech.auth.service.impl;

import com.ftech.auth.dto.LoginRequest;
import com.ftech.auth.entity.User;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.security.JwtTokenProvider;
import com.ftech.auth.service.AuthService;
import com.ftech.common.exception.AppException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new AppException("Invalid username or password", HttpStatus.UNAUTHORIZED));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AppException("exception.auth.failed", HttpStatus.UNAUTHORIZED);
        }

        return tokenProvider.generateToken(user.getUsername());
    }
}
