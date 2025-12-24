package com.ftech.auth.service;

import com.ftech.auth.dto.request.LoginRequest;

public interface AuthService {
    String login(LoginRequest request);

}
