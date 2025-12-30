package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.response.DepartmentResponse;
import com.ftech.qtht.entity.Department;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DepartmentMapper {
    DepartmentResponse toResponse(Department department);

    List<DepartmentResponse> toResponseList(List<Department> department);



}
