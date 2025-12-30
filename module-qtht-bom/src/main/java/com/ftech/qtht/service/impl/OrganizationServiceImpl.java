package com.ftech.qtht.service.impl;

import com.ftech.common.exception.QTHTException;
import com.ftech.common.helper.GenericSpecification;
import com.ftech.common.helper.ServiceHelper;
import com.ftech.common.helper.SystemUtils;
import com.ftech.qtht.dto.request.OrganizationAddRequest;
import com.ftech.qtht.dto.request.OrganizationEditRequest;
import com.ftech.qtht.dto.request.OrganizationFilterRequest;
import com.ftech.qtht.dto.response.OrganizationResponse;
import com.ftech.qtht.entity.Organization;
import com.ftech.qtht.entity.Person;
import com.ftech.qtht.mapper.OrganizationMapper;
import com.ftech.qtht.repository.OrganizationRepository;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.service.OrganizationService;
import com.ftech.util.web.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final OrganizationMapper organizationMapper;
    private final PersonRepository personRepository;

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> all(OrganizationFilterRequest filter) {
        Specification<Organization> specification = createSpecification(filter);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");
        Page<Organization> entities = organizationRepository.findAll(
                specification, ServiceHelper.createPageable(filter.getPageNumber(), filter.getPageSize(), sort));

        List<OrganizationResponse> responses = entities.getContent().stream()
                .map(organizationMapper::toResponse)
                .toList();

        return ServiceHelper.createResponse1(filter.getPageNumber(), filter.getPageSize(), entities, responses);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Response<OrganizationResponse> add(OrganizationAddRequest request) {
        validateRequest(request);

        Organization organization = organizationMapper.toEntity(request);

        organization.setIsDeleted(false);

        processParentAndLevel(request, organization);

        if (StringUtils.hasText(request.getLegalRepresentativeId())) {
            Person legalRep = personRepository.findById(request.getLegalRepresentativeId())
                    .orElseThrow(() -> new QTHTException("invalid.person.entity.not.found"));
            organization.setLegalRepresentative(legalRep);
        }

        Organization savedOrg = organizationRepository.save(organization);
        return Response.ok(organizationMapper.toResponse(savedOrg));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Response<OrganizationResponse> update(String id, OrganizationEditRequest request) {
        Organization organization = findEntityById(id);

        if (!organization.getCode().equals(request.getCode())
                && organizationRepository.existsByCode(request.getCode())) {
            throw new QTHTException("organization.code.already.exists", "Mã tổ chức đã tồn tại: " + request.getCode());
        }

        if (StringUtils.hasText(request.getTaxCode()) && !request.getTaxCode().equals(organization.getTaxCode())
                && organizationRepository.existsByTaxCode(request.getTaxCode())) {
            throw new QTHTException("organization.taxcode.already.exists",
                    "Mã số thuế đã tồn tại: " + request.getTaxCode());
        }

        organizationMapper.updateEntity(request, organization);

        boolean parentChanged = (request.getParentId() == null && organization.getParentId() != null)
                || (request.getParentId() != null && !request.getParentId().equals(organization.getParentId()));

        if (parentChanged) {
            processParentAndLevel(request, organization);
        }

        if (StringUtils.hasText(request.getLegalRepresentativeId())) {
            Person legalRep = personRepository.findById(request.getLegalRepresentativeId())
                    .orElseThrow(() -> new QTHTException("invalid.person.entity.not.found"));
            organization.setLegalRepresentative(legalRep);
        } else {
            organization.setLegalRepresentative(null);
        }

        Organization savedOrg = organizationRepository.save(organization);
        return Response.ok(organizationMapper.toResponse(savedOrg));
    }

    @Transactional(readOnly = true)
    protected Organization findEntityById(String id) {
        return organizationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new QTHTException("invalid.organization.entity.not.found"));
    }

    private void validateRequest(OrganizationAddRequest request) {
        if (organizationRepository.existsByCode(request.getCode())) {
            throw new QTHTException("organization.code.already.exists", "Mã tổ chức đã tồn tại: " + request.getCode());
        }
        if (StringUtils.hasText(request.getTaxCode()) && organizationRepository.existsByTaxCode(request.getTaxCode())) {
            throw new QTHTException("organization.taxcode.already.exists",
                    "Mã số thuế đã tồn tại: " + request.getTaxCode());
        }
    }

    private void processParentAndLevel(OrganizationAddRequest request, Organization organization) {

        if (!StringUtils.hasText(organization.getId())) {
            organization.setId(UUID.randomUUID().toString());
        }

        if (StringUtils.hasText(request.getParentId())) {
            Organization parent = organizationRepository.findById(request.getParentId())
                    .orElseThrow(
                            () -> new QTHTException("organization.parent.not.found", "Không tìm thấy tổ chức cha"));

            if (request.getLevel() != null
                    && request.getLevel() <= (parent.getLevel() != null ? parent.getLevel() : 0)) {
                throw new QTHTException("organization.level.invalid", "Cấp độ con phải lớn hơn cấp độ cha");
            }

            organization.setParent(parent);
            organization.setParentId(parent.getId());
            String parentPath = StringUtils.hasText(parent.getPath()) ? parent.getPath() : "/";
            organization.setPath(parentPath + organization.getId() + "/");
        } else {
            organization.setParent(null);
            organization.setParentId(null);
            organization.setPath("/" + organization.getId() + "/");

        }
    }

    private Specification<Organization> createSpecification(OrganizationFilterRequest filter) {
        Specification<Organization> specification = Specification
                .where(GenericSpecification.hasFieldIs("isDeleted", Boolean.FALSE));
        if (SystemUtils.isNotNullOrEmpty(filter.getKeyword())) {
            specification = specification.and(
                    GenericSpecification.<Organization>likeField("name", filter.getKeyword())
                            .or(GenericSpecification.likeField("code", filter.getKeyword()))
                            .or(GenericSpecification.likeField("shortName", filter.getKeyword())));
        }
        return specification;
    }
}
