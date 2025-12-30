package com.ftech.qtht.repository;

import com.ftech.qtht.entity.Menu;
import com.ftech.qtht.entity.RoleMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleMenuRepository extends JpaRepository<RoleMenu, String> {

    @Query("""
        select distinct m
        from RoleMenu rm
        join rm.menu m
        join rm.role r
        where r.code in :roleCodes
            and m.isDeleted = false
    """)
    List<Menu> findMenusByRoleCodes(@Param("roleCodes") List<String> roleCodes);


    @Query("""
    select count(rm) > 0
    from RoleMenu rm
    join rm.menu m
    join rm.role r
    where r.code in :roleCodes
      and m.api = :api
      and rm.action = :action
      and rm.appCode = r.appCode 
      and rm.appCode = m.appCode
      and m.isDeleted = false
""")
    boolean existsPermission(
            @Param("roleCodes") List<String> roleCodes,
            @Param("api") String api,
            @Param("action") String action
    );

    List<RoleMenu> findByRole_Code(String roleCode);

    void deleteByRole_CodeAndMenu_ApiAndAction(String roleCode, String api, String action);

    boolean existsByRole_CodeAndMenu_ApiAndActionAndMenu_IsDeletedFalse(String roleCode, String api, String action);

    void deleteByRole_IdAndAppCode(String roleId, String appCode);

    List<RoleMenu> findByRole_IdAndAppCode(String id, String appCode);
}
