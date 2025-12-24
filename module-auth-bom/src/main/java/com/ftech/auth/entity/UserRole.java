package com.ftech.auth.entity;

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
@Table(name = "user_role")
@IdClass(UserRole.UserRoleId.class)
public class UserRole {

        @Id
        @Column(name = "user_name", length = 50, nullable = false)
        private String userName;

        @Id
        @Column(name = "role_code", length = 50, nullable = false)
        private String roleCode;

        @Id
        @Column(name = "app_code", length = 50, nullable = false)
        private String appCode;

        private int status;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class UserRoleId implements Serializable {
                private String userName;
                private String roleCode;
                private String appCode;
        }
}
