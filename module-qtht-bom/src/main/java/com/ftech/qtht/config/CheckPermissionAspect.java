package com.ftech.qtht.config;

import com.ftech.auth.config.CustomUserDetail;
import com.ftech.auth.entity.User;
import com.ftech.common.exception.AppException;
import com.ftech.qtht.repository.RoleMenuRepository;
import com.ftech.qtht.service.PersonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class CheckPermissionAspect {

    private final RoleMenuRepository roleMenuRepository;
    private final PersonService personService;

    @Before("@annotation(checkPermission)")
    public void checkPermission(CheckPermission checkPermission) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !(authentication.getPrincipal() instanceof CustomUserDetail)) {
            throw new RuntimeException("Unauthenticated");
        }

        CustomUserDetail userDetail = (CustomUserDetail) authentication.getPrincipal();
        log.info("user : {}", userDetail.getUser().getUsername());
        User user = userDetail.getUser();


        if (user.getPersonId() != null && Boolean.TRUE.equals(personService.isAdmin(user.getPersonId()))) {
            return;
        }

        String api = checkPermission.api();
        String action = checkPermission.action();
        log.info("action : {}", action);
        List<String> roleCodes = userDetail.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        log.info("role: {}", roleCodes);
        boolean allowed = roleMenuRepository.existsPermission(
                roleCodes,
                api,
                action);

        if (!allowed) {
            throw new AppException(
                    "Bạn không có quyền truy cập api: " + api + " với quyền " + action,
                    HttpStatus.FORBIDDEN);
        }
    }
}
