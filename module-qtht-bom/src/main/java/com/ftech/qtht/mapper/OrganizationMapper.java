package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.request.OrganizationAddRequest;
import com.ftech.qtht.dto.request.OrganizationEditRequest;
import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.request.PersonUpdateRequest;
import com.ftech.qtht.dto.response.OrganizationResponse;
import com.ftech.qtht.dto.response.PersonResponse;
import com.ftech.qtht.entity.Organization;
import com.ftech.qtht.entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",  unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface OrganizationMapper {
    OrganizationResponse toResponse(Organization organization);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "children", ignore = true)
    @Mapping(target = "path", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "legalRepresentative", ignore = true)
    @Mapping(target = "parentId", ignore = true)
    @Mapping(target = "legalRepresentativeId", ignore = true)
    Organization toEntity(OrganizationAddRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "children", ignore = true)
    @Mapping(target = "path", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "legalRepresentative", ignore = true)
    @Mapping(target = "parentId", ignore = true)
    @Mapping(target = "legalRepresentativeId", ignore = true)
    void updateEntity(OrganizationEditRequest request, @MappingTarget Organization organization);
}
