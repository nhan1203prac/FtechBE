package com.ftech.qtht.service.impl;

import com.ftech.common.exception.AppException;
import com.ftech.qtht.dto.request.RoleMenuAssignRequest;
import com.ftech.qtht.dto.request.RolePermissionSaveRequest;
import com.ftech.qtht.dto.response.RoleMenuResponse;
import com.ftech.qtht.entity.Menu;
import com.ftech.qtht.entity.Role;
import com.ftech.qtht.entity.RoleMenu;
import com.ftech.qtht.mapper.RoleMenuMapper;
import com.ftech.qtht.repository.MenuRepository;
import com.ftech.qtht.repository.RoleMenuRepository;
import com.ftech.qtht.repository.RoleRepository;
import com.ftech.qtht.service.RoleMenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoleMenuServiceImpl implements RoleMenuService {

    private final RoleMenuRepository roleMenuRepository;
    private final RoleMenuMapper roleMenuMapper;
    private final RoleRepository roleRepository;
    private final MenuRepository menuRepository;

    @Override
    public RoleMenuResponse assignMenuToRole(RoleMenuAssignRequest request) {
        if (roleMenuRepository.existsByRole_CodeAndMenu_ApiAndActionAndMenu_IsDeletedFalse(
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
        return roleMenuRepository.findByRole_Code(roleCode)
                .stream()
                .map(roleMenuMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public void removePermission(String roleCode, String api, String action) {
        roleMenuRepository.deleteByRole_CodeAndMenu_ApiAndAction(roleCode, api, action);
    }

    @Override
    @Transactional
    public void savePermissions(RolePermissionSaveRequest request) {
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new AppException("Role not found", HttpStatus.NOT_FOUND));


        Map<String, Menu> menuMap = menuRepository.findByAppCode(request.getAppCode())
                .stream()
                .collect(Collectors.toMap(Menu::getId, m -> m));

        List<RoleMenu> currentPermissions = roleMenuRepository.findByRole_IdAndAppCode(role.getId(), request.getAppCode());
        Set<String> existingKeys = currentPermissions.stream()
                .map(p -> p.getMenu().getId() + "_" + p.getAction())
                .collect(Collectors.toSet());

        List<RoleMenu> newPermissionsToInsert = new ArrayList<>();

        for (var item : request.getPermissions()) {
            Menu menu = menuMap.get(item.getMenuId());

            if (menu == null) continue;

            checkAndAdd(newPermissionsToInsert, existingKeys, role, menu, "VIEW", item.isView(), request.getAppCode());
            checkAndAdd(newPermissionsToInsert, existingKeys, role, menu, "CREATE", item.isAdd(), request.getAppCode());
            checkAndAdd(newPermissionsToInsert, existingKeys, role, menu, "UPDATE", item.isEdit(), request.getAppCode());
            checkAndAdd(newPermissionsToInsert, existingKeys, role, menu, "DELETE", item.isDelete(), request.getAppCode());
        }

        if (!newPermissionsToInsert.isEmpty()) {
            roleMenuRepository.saveAll(newPermissionsToInsert);
        }
    }

    private void checkAndAdd(
            List<RoleMenu> toAdd,
            Set<String> existingKeys,
            Role role,
            Menu menu,
            String action,
            boolean isRequested,
            String appCode
    ) {
        String key = menu.getId() + "_" + action;
        if (isRequested && !existingKeys.contains(key)) {

            RoleMenu newPerm = RoleMenu.builder()
                    .role(role)
                    .menu(menu)
                    .action(action)
                    .appCode(appCode)
                    .name(menu.getName())

                    .build();
            newPerm.setIsDeleted(false);
            toAdd.add(newPerm);

            existingKeys.add(key);
        }
    }
}
