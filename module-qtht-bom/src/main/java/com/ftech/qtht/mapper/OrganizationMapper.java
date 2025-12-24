package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.response.PersonResponse;
import com.ftech.qtht.entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",  unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface OrganizationMapper {
    PersonResponse toResponse(Person person);
    Person toEntity(PersonAddRequest request);
}
