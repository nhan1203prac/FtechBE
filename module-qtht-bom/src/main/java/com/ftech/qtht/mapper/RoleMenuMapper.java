package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.request.RoleMenuAssignRequest;
import com.ftech.qtht.dto.response.RoleMenuResponse;
import com.ftech.qtht.entity.RoleMenu;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMenuMapper {

    RoleMenu toEntity(RoleMenuAssignRequest dto);

    RoleMenuResponse toResponseDTO(RoleMenu entity);
}
