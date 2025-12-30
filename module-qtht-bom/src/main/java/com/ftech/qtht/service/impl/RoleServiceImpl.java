package com.ftech.qtht.service.impl;


import com.ftech.common.exception.AppException;
import com.ftech.qtht.dto.request.RoleCreateRequest;
import com.ftech.qtht.dto.request.RoleUpdateRequest;
import com.ftech.qtht.dto.response.RoleResponse;
import com.ftech.qtht.entity.Role;
import com.ftech.qtht.mapper.RoleMapper;
import com.ftech.qtht.repository.RoleRepository;
import com.ftech.qtht.service.RoleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse create(RoleCreateRequest request) {
        System.out.println("Request AppCode: " + request.getAppCode()); // Bước 1: Kiểm tra DTO có data chưa



        if (roleRepository.existsByCodeAndAppCodeAndIsDeletedFalse(
                request.getCode(), request.getAppCode())) {
            throw new AppException("role exists", HttpStatus.BAD_REQUEST);
        }


        Role role = Role.builder()
                .code(request.getCode())
                .appCode(request.getAppCode())
                .name(request.getName())
                .status("A")
                .build();
        if(request.getDescription() != null){
            role.setDescription(request.getDescription());
        }
        role.setIsDeleted(false);
        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    public RoleResponse update(RoleUpdateRequest request) {

        Role role = roleRepository
                .findByCodeAndAppCodeAndIsDeletedFalse(request.getCode(), request.getAppCode())
                .orElseThrow(() ->
                        new AppException("role.not.found", HttpStatus.NOT_FOUND)
                );

        role.setName(request.getName());
        role.setDescription(request.getDescription());
        role.setStatus(request.getStatus());

        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    public List<RoleResponse> getRoleByAppCode(String appCode) {
        return roleMapper.toResponseList(
                roleRepository.findByAppCodeAndIsDeletedFalse(appCode)
        );
    }

    @Override
    @Transactional
    public void delete(String code, String appCode) {

        Role role = roleRepository
                .findByCodeAndAppCodeAndIsDeletedFalse(code, appCode)
                .orElseThrow(() ->
                        new AppException("role.not.found", HttpStatus.NOT_FOUND)
                );

        role.setIsDeleted(true);
        roleRepository.save(role);
    }

    @Override
    public List<RoleResponse> getAll() {
        return roleMapper.toResponseList(roleRepository.findByIsDeletedFalse());
    }
}


