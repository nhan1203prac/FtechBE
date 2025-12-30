package com.ftech.qtht.entity;

import com.ftech.common.domain.BaseEntity;
import lombok.*;

import jakarta.persistence.*;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menus", uniqueConstraints = {
                @UniqueConstraint(columnNames = {"app_code", "code"}),
                @UniqueConstraint(columnNames = {"app_code", "api"})}
)
public class Menu extends BaseEntity {

    @Column(length = 50, nullable = false)
    private String code;      // MENU_USER

    @Column(name = "app_code", length = 50, nullable = false)
    private String appCode;   // QTHT

    @Column(length = 200, nullable = false)
    private String api;       // /v1/users

    private String name;
    private String nameEn;
    @Column(name = "parent_code")
    private String parentCode;
    @Column(name = "order_index")
    private Integer orderIndex;
    @Column(name = "menu_type")
    private Short menuType;
    @Column(name = "is_public")
    private Boolean isPublic;
    private String icon;
}

