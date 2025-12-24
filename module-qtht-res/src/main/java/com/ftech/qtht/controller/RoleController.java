package com.ftech.qtht.controller;

import com.ftech.qtht.dto.request.RoleCreateRequest;
import com.ftech.qtht.dto.request.RoleUpdateRequest;
import com.ftech.qtht.dto.response.RoleResponse;
import com.ftech.qtht.entity.Role;
import com.ftech.qtht.service.RoleService;
import com.ftech.qtht.config.CheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/admin/roles")
@RequiredArgsConstructor
@Tag(name = "2. Quản lý Role", description = "Các API dành cho quản trị viên thiết lập quyền hạn")
public class RoleController {
    private final RoleService roleService;

    @Operation(summary = "Tạo mới Role", description = "Tạo một vai trò mới cho hệ thống dựa trên appCode")
    @PostMapping
    @CheckPermission(api = "/v1/admin/roles", action = "CREATE")
    public RoleResponse create(@RequestBody RoleCreateRequest request) {
        return roleService.create(request);
    }


    @Operation(summary = "Cập nhật Role", description = "Chỉnh sửa thông tin vai trò hiện có")
    @PutMapping
    @CheckPermission(api = "/v1/admin/roles", action = "UPDATE")
    public RoleResponse update(@RequestBody RoleUpdateRequest request) {
        return roleService.update(request);
    }

//    @Operation(summary = "Xóa Role", description = "Xóa vai trò dựa trên Code và AppCode (VD Code=ADMIN, appCode=QTHT)")
//    @DeleteMapping
//    @CheckPermission(api = "/v1/admin/roles", action = "DELETE")
//    public void delete(
//            @RequestParam("code") String code,
//            @RequestParam("appCode") String appCode) {
//        roleService.delete(code, appCode);
//    }

    @Operation(summary = "Lấy danh sách Role", description = "Lấy toàn bộ danh sách vai trò theo appCode(VD: appCode=QTHT)")
    @GetMapping
    @CheckPermission(api = "/v1/admin/roles", action = "VIEW")
    public List<RoleResponse> getAll(@RequestParam String appCode) {
        return roleService.getAll(appCode);
    }
}