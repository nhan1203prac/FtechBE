package com.ftech.qtht.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class RolePermissionSaveRequest {
    @JsonProperty("roleId")
    private String roleId;
    @JsonProperty("appCode")
    private String appCode;
    private List<PermissionDetail> permissions;

    @Data
    public static class PermissionDetail {
        @JsonProperty("menuId")
        private String menuId;
        private String name;
        private boolean view;
        private boolean add;
        private boolean edit;
        private boolean delete;
    }
}