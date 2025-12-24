package com.ftech.auth.repository;

import com.ftech.auth.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRole.UserRoleId> {
    boolean existsByUserNameAndRoleCodeAndAppCode(String userName, String roleCode, String appCode);
    List<UserRole> findByUserName(String userName);
}
