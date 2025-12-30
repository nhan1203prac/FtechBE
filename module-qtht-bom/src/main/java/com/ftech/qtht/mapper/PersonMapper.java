package com.ftech.qtht.mapper;

import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.request.PersonUpdateRequest;
import com.ftech.qtht.dto.response.PersonResponse;
import com.ftech.qtht.entity.Person;
import org.mapstruct.*;

@Mapper(componentModel = "spring",  unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PersonMapper {
    PersonResponse toResponse(Person person);
    Person toEntity(PersonAddRequest request);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(@MappingTarget Person entity, PersonUpdateRequest request);
}
