package com.ftech.qtht.service.impl;

import com.ftech.auth.entity.UserRole;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.repository.UserRoleRepository;
import com.ftech.qtht.entity.Menu;
import com.ftech.qtht.repository.MenuRepository;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.repository.RoleMenuRepository;
import com.ftech.qtht.service.MenuService;
import lombok.RequiredArgsConstructor;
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
        // 1. Find User to get Email
        var userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) return Collections.emptyList();
        String email = userOpt.get().getEmail();

        // 2. Find Person to check isAdmin
        var personOpt = personRepository.findByEmail(email);
        if (personOpt.isPresent() && Boolean.TRUE.equals(personOpt.get().getIsAdmin())) {
            // ADMIN: Return All Menus
            return menuRepository.findAll();
        }

        // 3. Normal User: Get Roles -> Menus
        List<String> roles = userRoleRepository.findByUserName(username).stream()
                .map(UserRole::getRoleCode)
                .collect(Collectors.toList());

        if (roles.isEmpty()) return Collections.emptyList();

        List<String> menuCodes = roleMenuRepository.findMenuCodesByRoles(roles);
        return menuRepository.findByCodeIn(menuCodes);
    }
}
