package com.ftech.qtht.controller;

import com.ftech.qtht.config.CheckPermission;
import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.request.PersonFilterRequest;
import com.ftech.qtht.dto.request.PersonUpdateRequest;
import com.ftech.qtht.service.PersonService;
import com.ftech.util.web.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.Parameter;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qlns/person")
@RequiredArgsConstructor
@Tag(name = "5. Quản lý Nhân viên (person)", description = "Các API quản lý thông tin nhân sự, tài khoản trong hệ thống")
public class PersonController {
    private final PersonService personService;

    @Operation(summary = "Danh sách người dùng (có lọc)",
            description = "Lấy danh sách người dùng dựa trên các tiêu chí lọc"
    )
    @GetMapping("/all")
    @CheckPermission(api = "/qlns/person/all", action = "VIEW")
    public Response<?> all(@ModelAttribute PersonFilterRequest filter) {
        return Response.ok(personService.all(filter));
    }

    @Operation(summary = "Tạo mới người dùng",
            description = "Thêm một nhân sự mới vào hệ thống. Trong request body"
    )
    @PostMapping("")
    @CheckPermission(api = "/qlns/person", action = "CREATE")
    public Response<?> create (@Valid @RequestBody PersonAddRequest apiRequest) {
        return  Response.ok(personService.createPerson(apiRequest));
    }

    @Operation(
            summary = "Cập nhật người dùng",
            description = "Cập nhật thông tin người dùng theo ID"
    )
    @PutMapping("/{id}")
    @CheckPermission(api = "/qlns/person/{id}", action = "UPDATE")
    public Response<?> update(
            @PathVariable String id,
            @Valid @RequestBody PersonUpdateRequest request
    ) {
        return Response.ok(personService.updatePerson(id, request));
    }

    @Operation(
            summary = "Xóa người dùng",
            description = "Xóa thông tin người dùng dựa trên ID (UUID)"
    )
    @DeleteMapping("/{id}")
    @CheckPermission(api = "/qlns/person/{id}", action = "DELETE")
    public Response<?> delete(@PathVariable String id) {
        personService.delete(id);
        return Response.ok();
    }


}
