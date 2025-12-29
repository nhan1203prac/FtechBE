package com.ftech.qtht.controller;

import com.ftech.auth.dto.request.RegisterRequest;
import com.ftech.common.response.ApiResponse;
import com.ftech.qtht.config.CheckPermission;
import com.ftech.qtht.service.UserAdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
@Tag(name = "4. Quản lý Người dùng (Users)", description = "Các API đăng ký tài khoản và thiết lập vai trò cho người dùng")
public class UserAdminController {

    private final UserAdminService userAdminService;

    @Operation(
            summary = "Đăng ký tài khoản mới",
            description = "Tạo tài khoản người dùng mới vào hệ thống."
    )
    @PostMapping("/register")
//    @CheckPermission(api = "/v1/users/register", action = "CREATE")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterRequest request) {
        userAdminService.register(request);
        return ResponseEntity.ok(ApiResponse.success("User registered successfully"));
    }

    @Operation(
            summary = "Gán Role cho Người dùng",
            description = "Cấp quyền (Role) cho một người dùng cụ thể dựa trên appCode. Ví dụ: appCode = 'QTHT'"
    )
    @PostMapping("/assign-role")
    @CheckPermission(api = "/v1/users/assign-role", action = "CREATE")
    public ResponseEntity<ApiResponse<String>> assignRole(
            @RequestParam("username") String username,
            @RequestParam("roleCode") String roleCode,
            @RequestParam("appCode") String appCode) {
        userAdminService.assignRole(username, roleCode, appCode);
        return ResponseEntity.ok(ApiResponse.success("Role assigned successfully"));
    }

    @Operation(
            summary = "Lấy danh sách Role của người dùng",
            description = "Trả về danh sách các mã Role (String) mà người dùng đang sở hữu"
    )
    @GetMapping("/{username}/roles")
    @CheckPermission(api = "/v1/users/{username}/roles", action = "VIEW")
    public ResponseEntity<ApiResponse<List<String>>> getUserRoles(@PathVariable String username) {
        return ResponseEntity.ok(ApiResponse.success(userAdminService.getRoles(username)));
    }
}