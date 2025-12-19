package com.ftech.qtht.service.impl;

import com.ftech.auth.dto.RegisterRequest;
import com.ftech.auth.entity.User;
import com.ftech.auth.entity.UserRole;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.repository.UserRoleRepository;
import com.ftech.qtht.entity.Role;
import com.ftech.qtht.repository.RoleRepository;

import com.ftech.common.exception.AppException;
import com.ftech.common.utils.Translator;
import com.ftech.qtht.entity.Person;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.service.UserAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserAdminServiceImpl implements UserAdminService {

    private final UserRepository userRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;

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
                .fullName(request.getFullName())
                .build();
        userRepository.save(user);

        // 2. Create Person (Profile in QTHT)
        if (!personRepository.existsByEmail(request.getEmail())) {
            Person person = Person.builder()
                    .name(request.getFullName())
                    .email(request.getEmail())
                    .activated(true)
                    .isAdmin(false)
                    .build();
            personRepository.save(person);
        }

        // 3. Assign Default Role (USER)
        String defaultRoleCode = "USER";
        if (!roleRepository.findByCode(defaultRoleCode).isPresent()) {
            String roleDesc = Translator.toLocale("role.description.user");
            roleRepository.save(Role.builder()
                    .code(defaultRoleCode)
                    .appCode("FTECHBE")
                    .description(roleDesc)
                    .build());
        }

        UserRole userRole = UserRole.builder()
                .userName(request.getUsername())
                .roleCode(defaultRoleCode)
                .appCode("FTECHBE")
                .status(1) // Active
                .build();

        userRoleRepository.save(userRole);
    }
}
