package com.ftech.qtht.service;

import com.ftech.auth.dto.request.RegisterRequest;

import java.util.List;

public interface UserAdminService {
    void register(RegisterRequest request);
    void assignRole(String username, String roleCode, String appCode);
    List<String> getRoles(String username);
}
