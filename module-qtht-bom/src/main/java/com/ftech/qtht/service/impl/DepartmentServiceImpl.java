package com.ftech.qtht.service.impl;

import com.ftech.common.exception.QTHTException;
import com.ftech.common.helper.GenericSpecification;
import com.ftech.common.helper.ServiceHelper;
import com.ftech.common.helper.SystemUtils;
import com.ftech.qtht.dto.request.DepartmentFilterRequest;
import com.ftech.qtht.dto.response.DepartmentResponse;
import com.ftech.qtht.entity.Department;

import com.ftech.qtht.mapper.DepartmentMapper;
import com.ftech.qtht.repository.DepartmentReposirory;
import com.ftech.qtht.service.DepartmentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentReposirory departmentReposirory;
    private final DepartmentMapper departmentMapper;

    @Transactional(readOnly = true)
    public Map<String , Object> all (DepartmentFilterRequest filter) {
        Specification<Department> specification = createSpecification(filter);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");
        Page<Department> entities = departmentReposirory.findAll(
                specification, ServiceHelper.createPageable(filter.getPageNumber(), filter.getPageSize(), sort)
        );
        List<DepartmentResponse> response = entities.getContent().stream().map(departmentMapper::toResponse).toList();
        return ServiceHelper.createResponse1(filter.getPageNumber(), filter.getPageSize(), entities , response);
    }

    public void delete(String id)  {
        Department department = findEntityId(id);
        department.setIsDeleted(true);
        departmentReposirory.save(department);
    }
    @Transactional(readOnly = true)
    private Department findEntityId (String id){
       return  departmentReposirory.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new QTHTException("invalid.department.entity.not.found"));

    }


    private Specification<Department> createSpecification (DepartmentFilterRequest filter){
        Specification<Department> specification = Specification.where(GenericSpecification.hasFieldIs("isDelete", Boolean.FALSE));
        if (SystemUtils.isNotNullOrEmpty(filter.getKeyword())) {
            specification = specification.and(
                    GenericSpecification.<Department>likeField("name", filter.getKeyword())
                            .or(GenericSpecification.likeField("code", filter.getKeyword()))
                            .or(GenericSpecification.likeField("shortName", filter.getKeyword())));
        }
        return  specification;
    }

}
