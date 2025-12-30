package com.ftech.qtht.service;

import com.ftech.qtht.dto.request.OrganizationAddRequest;
import com.ftech.qtht.dto.request.OrganizationEditRequest;
import com.ftech.qtht.dto.request.OrganizationFilterRequest;
import com.ftech.qtht.dto.response.OrganizationResponse;
import com.ftech.util.web.Response;

import java.util.Map;

public interface OrganizationService {
    Map<String, Object> all(OrganizationFilterRequest filter);

    Response<OrganizationResponse> add(OrganizationAddRequest request);

    Response<OrganizationResponse> update(String id, OrganizationEditRequest request);
}
