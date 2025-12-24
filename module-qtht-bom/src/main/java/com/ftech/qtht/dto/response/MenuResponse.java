package com.ftech.qtht.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MenuResponse {

    private String id;

    private String code;
    private String appCode;
    private String api;

    private String name;
    private String nameEn;

    private String parentCode;
    private Integer orderIndex;

    private Short menuType;
    private Boolean isPublic;
    private String icon;
}