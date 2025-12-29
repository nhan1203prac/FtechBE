package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.request.MenuSaveRequest;
import com.ftech.qtht.dto.response.MenuResponse;
import com.ftech.qtht.entity.Menu;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface MenuMapper {

    MenuResponse toResponse(Menu menu);

    List<MenuResponse> toResponseList(List<Menu> menus);

    Menu toEntity(MenuSaveRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(@MappingTarget Menu menu, MenuSaveRequest request);
}