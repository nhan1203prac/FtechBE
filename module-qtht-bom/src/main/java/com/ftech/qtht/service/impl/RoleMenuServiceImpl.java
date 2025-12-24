package com.ftech.qtht.service.impl;

import com.ftech.common.exception.AppException;
import com.ftech.qtht.dto.request.RoleMenuAssignRequest;
import com.ftech.qtht.dto.response.RoleMenuResponse;
import com.ftech.qtht.entity.RoleMenu;
import com.ftech.qtht.mapper.RoleMenuMapper;
import com.ftech.qtht.repository.RoleMenuRepository;
import com.ftech.qtht.service.RoleMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleMenuServiceImpl implements RoleMenuService {

    private final RoleMenuRepository roleMenuRepository;
    private final RoleMenuMapper roleMenuMapper;

    @Override
    public RoleMenuResponse assignMenuToRole(RoleMenuAssignRequest request) {
        if (roleMenuRepository.existsByRole_CodeAndMenu_ApiAndAction(
                request.getRoleCode(),
                request.getApi(),
                request.getAction())) {
            throw new AppException("exception.roleMenu.exists", HttpStatus.BAD_REQUEST);
        }

        RoleMenu roleMenu = roleMenuMapper.toEntity(request);
        RoleMenu saved = roleMenuRepository.save(roleMenu);

        return roleMenuMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleMenuResponse> getMenusByRole(String roleCode) {
        return roleMenuRepository.findByRoleCode(roleCode)
                .stream()
                .map(roleMenuMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public void removePermission(String roleCode, String api, String action) {
        roleMenuRepository.deleteByRole_CodeAndMenu_ApiAndAction(roleCode, api, action);
    }
}
