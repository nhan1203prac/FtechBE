package com.ftech.qtht.service.impl;

import com.ftech.auth.entity.UserRole;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.repository.UserRoleRepository;
import com.ftech.common.exception.AppException;
import com.ftech.qtht.dto.request.MenuSaveRequest;
import com.ftech.qtht.dto.response.MenuResponse;
import com.ftech.qtht.entity.Menu;
import com.ftech.qtht.mapper.MenuMapper;
import com.ftech.qtht.repository.MenuRepository;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.repository.RoleMenuRepository;
import com.ftech.qtht.service.MenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final UserRoleRepository userRoleRepository;
    private final RoleMenuRepository roleMenuRepository;
    private final MenuRepository menuRepository;
    private final UserRepository userRepository;
    private final PersonRepository personRepository;
    private final MenuMapper menuMapper;


    @Override
    public List<MenuResponse> getMenusForUser(String username) {

        var userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) return Collections.emptyList();

        String email = userOpt.get().getEmail();

        var personOpt = personRepository.findByEmail(email);
        if (personOpt.isPresent() && Boolean.TRUE.equals(personOpt.get().getIsAdmin())) {
            return menuMapper.toResponseList(
                    menuRepository.findByIsDeletedFalse()
            );
        }

        List<String> roleCodes = userRoleRepository.findByUserName(username)
                .stream()
                .map(UserRole::getRoleCode)
                .toList();

        if (roleCodes.isEmpty()) return Collections.emptyList();

        return menuMapper.toResponseList(
                roleMenuRepository.findMenusByRoleCodes(roleCodes)
        );
    }


    @Override
    public List<MenuResponse> getAllMenus() {
        return menuMapper.toResponseList(
                menuRepository.findByIsDeletedFalse()
        );
    }


    @Override
    public Menu getById(String id) {
        return menuRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new AppException("Menu not found with ID: " + id));
    }

    @Override
    public MenuResponse create(MenuSaveRequest request) {

        if (menuRepository.existsByCodeAndIsDeletedFalse(request.getCode())) {
            throw new AppException("Code menu existed");
        }

        log.info("Dữ liệu nhận được: api={}, appCode={}", request.getApi(), request.getAppCode());

        Menu menu = new Menu();
        menu.setCode(request.getCode());
        menu.setName(request.getName());
        menu.setNameEn(request.getNameEn());

        menu.setApi(request.getApi());
        menu.setAppCode(request.getAppCode());

        menu.setParentCode(request.getParentCode());
        menu.setOrderIndex(request.getOrderIndex());
        menu.setMenuType(request.getMenuType());
        menu.setIsPublic(request.getIsPublic());
        menu.setIsDeleted(false);

        if (menu.getApi() == null) {
            log.error("API vẫn bị NULL trước khi lưu!");
        }

        return menuMapper.toResponse(menuRepository.save(menu));
    }



    @Override
    public MenuResponse update(String id, MenuSaveRequest request) {

        Menu menu = getById(id);

        menuMapper.updateEntity(menu, request);

        return menuMapper.toResponse(menuRepository.save(menu));
    }



    @Override
    public void delete(String id) {
        Menu menu = getById(id);
        menu.setIsDeleted(true);
        menuRepository.save(menu);
    }
}
