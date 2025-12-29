package com.ftech.qtht.service.impl;

import com.ftech.common.exception.QTHTException;
import com.ftech.common.helper.GenericSpecification;
import com.ftech.common.helper.ServiceHelper;
import com.ftech.common.helper.SystemUtils;
import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.request.PersonFilterRequest;
import com.ftech.qtht.dto.request.PersonUpdateRequest;
import com.ftech.qtht.dto.response.PersonResponse;
import com.ftech.qtht.entity.Person;
import com.ftech.qtht.mapper.PersonMapper;
import com.ftech.qtht.repository.PersonRepository;
import com.ftech.qtht.service.PersonService;
import com.ftech.util.web.Response;
import jdk.jfr.Category;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class PersonServiceImpl implements PersonService {
    private final PersonRepository personRepository;
    private final PersonMapper personMapper;

    @Transactional(readOnly = true)
    public Map<String, Object> all(PersonFilterRequest filter) {
        Specification<Person> specification = createSpecification(filter);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");

        Page<Person> entities = personRepository.findAll(
                specification, ServiceHelper.createPageable(filter.getPageNumber(), filter.getPageSize(), sort));

        List<PersonResponse> responses = entities.getContent().stream().map(personMapper::toResponse).toList();

        return ServiceHelper.createResponse1(filter.getPageNumber(), filter.getPageSize(), entities, responses);

    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public Response<PersonResponse> createPerson(PersonAddRequest request) {
        try {
            if (request.getCode() != null && personRepository.existsByCode(request.getCode())) {
                return Response.error("Mã " + request.getCode() + " đã tồn tại trong hệ thống");
            }
            Person person = new Person();
            person.setId(UUID.randomUUID().toString());
            person.setCode(request.getCode());
            person.setName(request.getName());
            person.setShortName(request.getShortName());
            person.setEmail(request.getEmail());
            person.setPhone(request.getPhone());
            person.setDob(request.getDob());
            person.setGender(request.getGender());
            person.setAddress(request.getAddress());
            person.setDescription(request.getDescription());
            person.setIsAdmin(request.getIsAdmin());
            person.setActivated(request.getActivated());
            person.setJobTitle(request.getJobTitle());

            Person savedPerson = personRepository.save(person);
            PersonResponse response = personMapper.toResponse(savedPerson);
            return Response.ok(response);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public Response<PersonResponse> updatePerson(String id, PersonUpdateRequest request) {

        Person person = findEntityId(id);

        personMapper.updateEntity(person, request);

        Person saved = personRepository.save(person);

        return Response.ok(personMapper.toResponse(saved));
    }

    @Override
    public boolean isAdmin(String id) {
        return personRepository.findById(id)
                .map(Person::getIsAdmin)
                .orElse(false);
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public void delete(String id) {
        Person person = findEntityId(id);
        person.setIsDeleted(true);
        personRepository.save(person);

    }

    @Transactional(readOnly = true)
    protected Person findEntityId(String id) {
        return personRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new QTHTException("invalid.agency.entity.not.found"));
    }

    private Specification<Person> createSpecification(PersonFilterRequest filter) {
        Specification<Person> specification = Specification
                .where(GenericSpecification.hasFieldIs("isDeleted", Boolean.FALSE));
        if (SystemUtils.isNotNullOrEmpty(filter.getKeyword())) {
            specification = specification.and(
                    GenericSpecification.<Person>likeField("name", filter.getKeyword())
                            .or(GenericSpecification.likeField("code", filter.getKeyword()))
                            .or(GenericSpecification.likeField("shortName", filter.getKeyword())));
        }
        return specification;
    }

}
