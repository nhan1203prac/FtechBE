package com.ftech.qtht.entity;

import com.ftech.common.domain.BaseEntity;
import lombok.*;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "role_menu")
@IdClass(RoleMenu.RoleMenuId.class)
public class RoleMenu extends BaseEntity {

    @Id
    @Column(name = "role_code", length = 50, nullable = false)
    private String roleCode;

    @Id
    @Column(name = "menu_code", length = 50, nullable = false)
    private String menuCode;

    @Column(name = "app_code", length = 50, nullable = false)
    private String appCode;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RoleMenuId implements Serializable {
        private String roleCode;
        private String menuCode;
    }
}
