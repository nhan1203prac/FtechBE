package com.ftech.qtht.service.impl;

import com.ftech.auth.entity.UserRole;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.repository.UserRoleRepository;
import com.ftech.common.exception.AppException;
import com.ftech.qtht.dto.request.MenuSaveRequest;
import com.ftech.qtht.entity.Menu;
import com.ftech.qtht.repository.MenuRepository;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.repository.RoleMenuRepository;
import com.ftech.qtht.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final UserRoleRepository userRoleRepository;
    private final RoleMenuRepository roleMenuRepository;
    private final MenuRepository menuRepository;
    private final UserRepository userRepository;
    private final PersonRepository personRepository;

    @Override
    public List<Menu> getMenusForUser(String username) {

        var userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) return Collections.emptyList();

        String email = userOpt.get().getEmail();

        var personOpt = personRepository.findByEmail(email);
        if (personOpt.isPresent() && Boolean.TRUE.equals(personOpt.get().getIsAdmin())) {
            return menuRepository.findAll();
        }

        List<String> roleCodes = userRoleRepository.findByUserName(username)
                .stream()
                .map(UserRole::getRoleCode)
                .toList();

        if (roleCodes.isEmpty()) return Collections.emptyList();

        return roleMenuRepository.findMenusByRoleCodes(roleCodes);
    }


    @Override
    public List<Menu> getAllMenus() {
        return menuRepository.findAll();
    }

    @Override
    public Menu getById(String id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new AppException("Menu not found with ID: " + id));
    }

    @Override
    public Menu create(MenuSaveRequest request) {
        if (menuRepository.existsByCode(request.getCode())) {
            throw new AppException("Code menu existed");
        }
        Menu menu = new Menu();
        BeanUtils.copyProperties(request, menu);
        return menuRepository.save(menu);
    }

    @Override
    public Menu update(MenuSaveRequest request) {
        Menu menu = getById(request.getId());
        BeanUtils.copyProperties(request, menu, "id", "code");
        return menuRepository.save(menu);
    }

    @Override
    public void delete(String id) {
        Menu menu = getById(id);
        menuRepository.delete(menu);
    }
}
