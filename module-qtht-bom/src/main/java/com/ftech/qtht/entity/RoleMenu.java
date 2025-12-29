package com.ftech.qtht.entity;

import com.ftech.common.domain.BaseEntity;
import lombok.*;

import jakarta.persistence.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "role_menu",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"role_id", "menu_id", "action"})
        }
)
public class RoleMenu extends BaseEntity{
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_id", nullable = false)
    private Menu menu;

//    @Column(name = "data_action")
//    private Integer dataAction;

    @Column(length = 20, nullable = false)
    private String action; // VIEW, CREATE, UPDATE

    private String name;
    @Column(name = "app_code", length = 50, nullable = false)
    private String appCode;



}
