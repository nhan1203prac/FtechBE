package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.request.RoleMenuAssignRequest;
import com.ftech.qtht.dto.response.RoleMenuResponse;
import com.ftech.qtht.entity.RoleMenu;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMenuMapper {

    RoleMenu toEntity(RoleMenuAssignRequest dto);

    @Mapping(source = "role.code", target = "roleCode") // Lấy code từ thực thể Role
    @Mapping(source = "menu.id", target = "menuId")
    @Mapping(source = "menu.api", target = "api")      // Lấy api từ thực thể Menu
    @Mapping(source = "action", target = "action")     // Lấy action từ RoleMenu
    @Mapping(source = "appCode", target = "appCode")
    @Mapping(source = "name", target = "name")

        // Lấy appCode từ RoleMenu
    RoleMenuResponse toResponseDTO(RoleMenu roleMenu);
}
