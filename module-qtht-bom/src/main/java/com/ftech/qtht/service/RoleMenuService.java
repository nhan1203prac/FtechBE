package com.ftech.qtht.service;

import com.ftech.qtht.dto.request.RoleMenuAssignRequest;
import com.ftech.qtht.dto.request.RolePermissionSaveRequest;
import com.ftech.qtht.dto.response.RoleMenuResponse;
import com.ftech.qtht.entity.RoleMenu;

import java.util.List;

public interface RoleMenuService {
    RoleMenuResponse assignMenuToRole(RoleMenuAssignRequest request);

    List<RoleMenuResponse> getMenusByRole(String roleCode);

    void removePermission(String roleCode, String api, String action);

    void savePermissions(RolePermissionSaveRequest request);
}
