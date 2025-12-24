package com.ftech.qtht.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleMenuResponse {
    private String roleCode;
    private String api;
    private String action;
    private String appCode;
}