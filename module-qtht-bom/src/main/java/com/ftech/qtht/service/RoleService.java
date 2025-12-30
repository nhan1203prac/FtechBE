package com.ftech.qtht.service;


import com.ftech.qtht.dto.request.RoleCreateRequest;
import com.ftech.qtht.dto.request.RoleUpdateRequest;
import com.ftech.qtht.dto.response.RoleResponse;
import com.ftech.qtht.entity.Role;

import java.util.List;

public interface RoleService {

    RoleResponse create(RoleCreateRequest request);

    RoleResponse update(RoleUpdateRequest request);

    List<RoleResponse> getRoleByAppCode(String appCode);

    void delete(String code, String appCode);


    List<RoleResponse> getAll();
}

