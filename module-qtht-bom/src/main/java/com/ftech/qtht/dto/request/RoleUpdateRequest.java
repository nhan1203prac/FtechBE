package com.ftech.qtht.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class RoleUpdateRequest {
    private String code;
    private String appCode;
    private String name;
    private String description;
    private String status;
}
