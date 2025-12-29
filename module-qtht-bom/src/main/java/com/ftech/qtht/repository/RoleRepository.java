package com.ftech.qtht.repository;


import com.ftech.qtht.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<com.ftech.qtht.entity.Role, String> {
    boolean existsByCodeAndAppCodeAndIsDeletedFalse(String code, String appCode);

    Optional<com.ftech.qtht.entity.Role> findByCodeAndAppCodeAndIsDeletedFalse(String roleCode, String appCode);

    List<Role> findByAppCodeAndIsDeletedFalse(String appCode);
    List<Role> findByIsDeletedFalse();

}
