package com.ftech.auth.service;

import com.ftech.auth.dto.LoginRequest;
import com.ftech.auth.dto.RegisterRequest;

public interface AuthService {
    String login(LoginRequest request);
}
