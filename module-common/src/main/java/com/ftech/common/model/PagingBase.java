package com.ftech.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagingBase {
    private Integer pageNumber;
    private Integer pageSize;

    public Integer getPageNumber() {
        return pageNumber == null ? 0 : pageNumber;
    }
    public Integer getPageSize() {
        return  pageSize == null ? 10 : pageSize;
    }
}
