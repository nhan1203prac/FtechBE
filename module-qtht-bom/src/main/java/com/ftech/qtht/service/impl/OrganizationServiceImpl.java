package com.ftech.qtht.service.impl;

import com.ftech.common.helper.GenericSpecification;
import com.ftech.common.helper.ServiceHelper;
import com.ftech.common.helper.SystemUtils;
import com.ftech.qtht.dto.request.OrganizationFilterRequest;
import com.ftech.qtht.dto.request.PersonFilterRequest;
import com.ftech.qtht.entity.Organization;
import com.ftech.qtht.entity.Person;
import com.ftech.qtht.mapper.OrganizationMapper;
import com.ftech.qtht.repository.OrganizationRepository;
import com.ftech.qtht.service.OrganizationService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final OrganizationMapper organizationMapper;

    @Transactional(readOnly = true)
    public Map<String, Object> all (OrganizationFilterRequest filter) {
        Specification<Organization> specification = createSpecification(filter);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");
        Page<Organization>  entities = organizationRepository.findAll(
            specification, ServiceHelper.createPageable(filter.getPageNumber(), filter.getPageSize() , sort)

        );
        List<Organization> responses = entities.getContent().stream().toList();

        return ServiceHelper.createResponse1( filter.getPageNumber(), filter.getPageSize(), entities , responses );
    }

    private Specification<Organization> createSpecification(OrganizationFilterRequest filter) {
        Specification<Organization> specification = Specification.where(GenericSpecification.hasFieldIs("isDeleted", Boolean.FALSE));
        if (SystemUtils.isNotNullOrEmpty(filter.getKeyword())) {
            specification = specification.and(
                GenericSpecification.<Organization>likeField("name", filter.getKeyword())
                    .or(GenericSpecification.likeField("code", filter.getKeyword()))
                    .or(GenericSpecification.likeField("shortName", filter.getKeyword()))
            );
        }
        return specification;
    }






}
