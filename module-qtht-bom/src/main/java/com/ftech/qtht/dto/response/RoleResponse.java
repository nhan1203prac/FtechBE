package com.ftech.qtht.dto.response;

import lombok.*;

@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleResponse {

    private String code;
    private String appCode;
    private String name;
    private String description;
    private String status;
}