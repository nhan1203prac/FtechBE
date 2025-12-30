package com.ftech.qtht.service.impl;

import com.ftech.auth.dto.request.RegisterRequest;
import com.ftech.qtht.entity.Role;
import com.ftech.auth.entity.User;
import com.ftech.auth.entity.UserRole;
import com.ftech.qtht.repository.RoleRepository;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.repository.UserRoleRepository;


import com.ftech.common.exception.AppException;
import com.ftech.common.utils.Translator;
import com.ftech.qtht.entity.Person;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.service.UserAdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserAdminServiceImpl implements UserAdminService {

    private final UserRepository userRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;


    private static final String APP_CODE = "QLHT";
    private static final String DEFAULT_ROLE = "STAFF";

    @Override
    @Transactional
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new AppException("exception.user.exists", HttpStatus.BAD_REQUEST);
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException("exception.email.exists", HttpStatus.BAD_REQUEST);
        }

        // 1. Create User (Identity)
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .fullName(request.getFullname())
                .build();
        user.setIsDeleted(false);
        userRepository.save(user);


        // 2. Create Person (Profile in QTHT)
        if (!personRepository.existsByEmail(request.getEmail())) {
            Person person = Person.builder()
                    .name(request.getFullname())
                    .email(request.getEmail())
                    .activated(true)
                    .isAdmin(false)

                    .build();

            personRepository.save(person);
            user.setPersonId(person.getId());
        }


        // 3. Assign Default Role (USER)
        if (!roleRepository.existsByCodeAndAppCodeAndIsDeletedFalse(DEFAULT_ROLE, APP_CODE)) {
            Role role = Role.builder()
                    .code(DEFAULT_ROLE)
                    .appCode(APP_CODE)
                    .name("User")
                    .description(Translator.toLocale("role.description.user"))
                    .status("A")
                    .build();
            role.setIsDeleted(false);
            roleRepository.save(role);
        }
        UserRole userRole = UserRole.builder()
                .userName(request.getUsername())
                .roleCode(DEFAULT_ROLE)
                .appCode(APP_CODE)
                .status(1)
                .build();
        userRoleRepository.save(userRole);
    }

    @Override
    @Transactional
    public void assignRole(String username, String roleCode, String appCode) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new AppException("exception.user.not.found", HttpStatus.NOT_FOUND));
        log.info("role code: {}, appCode: {}", roleCode, appCode);
        Role role = roleRepository.findByCodeAndAppCodeAndIsDeletedFalse(roleCode, appCode)
                .orElseThrow(() -> new AppException("exception.role.not.found", HttpStatus.NOT_FOUND));

        boolean exists = userRoleRepository.existsByUserNameAndRoleCodeAndAppCode(username, roleCode, appCode);
        if (exists) {
            throw new AppException("exception.userRole.exists", HttpStatus.BAD_REQUEST);
        }

        UserRole userRole = UserRole.builder()
                .userName(username)
                .roleCode(roleCode)
                .appCode(appCode)
                .status(1)
                .build();
        userRoleRepository.save(userRole);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getRoles(String username) {
        return userRoleRepository.findByUserName(username).stream()
                .map(UserRole::getRoleCode)
                .toList();
    }
}
