package com.ftech.auth.controller;

import com.ftech.auth.dto.request.LoginRequest;
import com.ftech.auth.service.AuthService;
import com.ftech.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
@Tag(name = "1. Xác thực (Auth)", description = "API để Login vào hệ thống")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Đăng nhập", description = "Nhận username/password và trả về JWT Token")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success(token));
    }
}