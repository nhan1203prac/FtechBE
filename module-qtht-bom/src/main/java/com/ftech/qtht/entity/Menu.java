package com.ftech.qtht.entity;

import com.ftech.common.domain.BaseEntity;
import lombok.*;

import jakarta.persistence.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menus")
public class Menu extends BaseEntity {

    @Column(length = 50)
    private String code;

    @Column(length = 50)
    private String appCode;

    @Column(length = 500)
    private String name;

    @Column(name = "name_en", length = 500)
    private String nameEn;

    @Column(length = 2)
    private String status;

    @Column(name = "parent_code", length = 50)
    private String parentCode;

    @Column(name = "order_index")
    private Integer orderIndex;

    @Column(length = 500)
    private String url;

    @Column(name = "menu_type")
    private Short menuType;

    @Column(name = "is_public")
    private Boolean isPublic;

    private String icon;
}
