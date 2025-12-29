package com.ftech.qtht.controller;

import com.ftech.common.response.ApiResponse;
import com.ftech.qtht.config.CheckPermission;
import com.ftech.qtht.dto.request.RoleMenuAssignRequest;
import com.ftech.qtht.dto.request.RolePermissionSaveRequest;
import com.ftech.qtht.entity.RoleMenu;
import com.ftech.qtht.service.RoleMenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/admin/role-menus")
@RequiredArgsConstructor
@Tag(name = "5. Phân quyền Menu (Role-Menu)", description = "Các API thiết lập Menu(permission) nào được xuất hiện cho Role nào")
public class RoleMenuController {

    private final RoleMenuService roleMenuService;

//    @Operation(
//            summary = "Gán Menu cho Role",
//            description = "Thiết lập mối quan hệ giữa một vai trò và một menu cụ thể"
//    )
//    @PostMapping("/assign")
////    @CheckPermission(api = "/v1/role-menus/assign", action = "CREATE")
//    public ResponseEntity<ApiResponse<?>> assignMenuToRole(@RequestBody RoleMenuAssignRequest request) {
//        return ResponseEntity.ok(
//                ApiResponse.success(
//                        roleMenuService.assignMenuToRole(request),
//                        "Menu assigned to role successfully"));
//    }


    @Operation(summary = "Lấy danh sách Menu theo Role", description = "Trả về tất cả các bản ghi RoleMenu của một Role cụ thể")
    @GetMapping("/role/{roleCode}")
    @CheckPermission(api = "/v1/admin/role-menus/role/{roleCode}", action = "VIEW")
    public ResponseEntity<ApiResponse<List<?>>> getMenusByRole(
            @PathVariable("roleCode") String roleCode) {
        return ResponseEntity.ok(ApiResponse.success(roleMenuService.getMenusByRole(roleCode)));
    }


    @Operation(summary = "Gỡ Menu khỏi Role", description = "Xóa bỏ quyền truy cập vào một Menu của một Role nhất định")
    @DeleteMapping("/role/{roleCode}/menu/{menuCode}")
    @CheckPermission(api = "/v1/admin/role-menus/role/{roleCode}/menu/{menuCode}", action = "DELETE")
    public ResponseEntity<ApiResponse<String>> removePermission(
            @PathVariable String roleCode,
            @RequestParam String api,
            @RequestParam String action) {

        roleMenuService.removePermission(roleCode, api, action);
        return ResponseEntity.ok(ApiResponse.success("Permission removed successfully"));
    }

    @Operation(summary = "Lưu tất cả quyền cho một vai trò - assign role to menu",
            description = "Xóa toàn bộ quyền cũ và ghi đè quyền mới dựa trên danh sách tick chọn từ UI")
    @PostMapping("/save-all")
    @CheckPermission(api = "/v1/admin/role-menus/save-all", action = "UPDATE")
    public ResponseEntity<ApiResponse<String>> saveAllPermissions(@RequestBody RolePermissionSaveRequest request) {
        roleMenuService.savePermissions(request);
        return ResponseEntity.ok(ApiResponse.success("Lưu phân quyền thành công"));
    }
}