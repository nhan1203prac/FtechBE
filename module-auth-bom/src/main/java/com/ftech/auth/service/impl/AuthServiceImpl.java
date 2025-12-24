package com.ftech.auth.service.impl;

import com.ftech.auth.config.CustomUserDetail;
import com.ftech.auth.dto.request.LoginRequest;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.security.JwtTokenProvider;
import com.ftech.auth.service.AuthService;
import com.ftech.common.exception.AuthException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final JwtTokenProvider tokenProvider;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    @Override
    public String login(LoginRequest request) {
        try {
            System.out.println(passwordEncoder.encode("123456"));
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
            CustomUserDetail customUserDetail = (CustomUserDetail) authentication.getPrincipal();
            return tokenProvider.generateToken(customUserDetail.getUsername());

        } catch (Exception e) {
            throw new AuthException("Username or password is incorrect");
        }

    }


}
