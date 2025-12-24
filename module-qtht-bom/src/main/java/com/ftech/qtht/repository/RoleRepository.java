package com.ftech.qtht.repository;


import com.ftech.qtht.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<com.ftech.qtht.entity.Role, String> {
    boolean existsByCodeAndAppCode(String code, String appCode);

    Optional<com.ftech.qtht.entity.Role> findByCodeAndAppCode(String roleCode, String appCode);

    List<Role> findByAppCode(String appCode);
}
