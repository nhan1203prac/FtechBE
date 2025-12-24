package com.ftech.qtht.controller;

import com.ftech.common.response.ApiResponse;
import com.ftech.qtht.config.CheckPermission;
import com.ftech.qtht.dto.request.MenuSaveRequest;
import com.ftech.qtht.entity.Menu;
import com.ftech.qtht.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/menus")
@RequiredArgsConstructor
@Tag(name = "3. Quản lý Menu (QTHT)", description = "Các API quản lý sơ đồ menu, phân quyền hiển thị theo người dùng")
public class MenuController {
    private final MenuService menuService;

    @Operation(summary = "Lấy menu theo người dùng",
            description = "Nhận username va trả về danh sách menu(permisison) mà người dùng cụ thể được phép nhìn thấy"
    )
    @GetMapping("/user/{username}")
    @CheckPermission(api = "/v1/menus/user/{username}", action = "VIEW")
    public List<Menu> getMenusForUser(@PathVariable String username) {
        return menuService.getMenusForUser(username);
    }

    @Operation(summary = "Lấy tất cả menu",
            description = "Lấy toàn bộ cấu trúc menu có trong hệ thống")
    @GetMapping("")
    @CheckPermission(api = "/v1/menus", action = "VIEW")
    public ResponseEntity<ApiResponse<List<Menu>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(menuService.getAllMenus()));
    }

    @Operation(summary = "Chi tiết menu",
            description = "Lấy thông tin chi tiết của một menu dựa trên ID")
    @GetMapping("/{id}")
    @CheckPermission(api = "/v1/menus", action = "VIEW")
    public ResponseEntity<ApiResponse<Menu>> getById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(menuService.getById(id)));
    }

    @Operation(summary = "Tạo mới menu",
            description = "Tạo một menu mới. Lưu ý: appCode trong request nên để là 'QTHT' nếu thuộc module quản trị hệ thống."
    )
    @PostMapping("")
    @CheckPermission(api = "/v1/menus", action = "CREATE")
    public ResponseEntity<ApiResponse<Menu>> create(@Valid @RequestBody MenuSaveRequest request) {
        return ResponseEntity.ok(ApiResponse.success(menuService.create(request)));
    }

    @Operation(summary = "Cập nhật menu", description = "Chỉnh sửa thông tin menu hiện có.")
    @PutMapping("")
    @CheckPermission(api = "/v1/menus", action = "UPDATE")
    public ResponseEntity<ApiResponse<Menu>> update(@Valid @RequestBody MenuSaveRequest request) {
        return ResponseEntity.ok(ApiResponse.success(menuService.update(request)));
    }

//    @Operation(summary = "Xóa menu", description = "Xóa vĩnh viễn một menu khỏi hệ thống.")
//    @DeleteMapping("/{id}")
//    @CheckPermission(api = "/v1/menus", action = "DELETE")
//    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
//        menuService.delete(id);
//        return ResponseEntity.ok(ApiResponse.success("Delete success"));
//    }
}