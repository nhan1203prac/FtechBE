package com.ftech.qtht.repository;

import com.ftech.qtht.entity.RoleMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleMenuRepository extends JpaRepository<RoleMenu, RoleMenu.RoleMenuId> {
    
    @Query("SELECT rm.menuCode FROM RoleMenu rm WHERE rm.roleCode IN :roles")
    List<String> findMenuCodesByRoles(List<String> roles);
}
