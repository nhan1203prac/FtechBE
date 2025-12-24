package com.ftech.qtht.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class MenuSaveRequest {
    private String id;
    @NotBlank(message = "menu.code.not_blank\"")
    private String code;

    private String appCode;

    @NotBlank(message = "menu.name.not_blank")
    private String name;

    private String nameEn;
    private String parentCode;
    private String url;
    private String icon;
    private Integer orderIndex;
    private Short menuType;
    private Boolean isPublic = false;
    private String status = "1";
}