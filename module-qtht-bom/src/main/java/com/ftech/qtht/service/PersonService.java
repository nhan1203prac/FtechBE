package com.ftech.qtht.service;

import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.request.PersonFilterRequest;
import com.ftech.qtht.dto.request.PersonUpdateRequest;
import com.ftech.qtht.dto.response.PersonResponse;
import com.ftech.qtht.entity.Person;
import com.ftech.util.web.Response;

import java.util.Map;
import java.util.Optional;

public interface PersonService {
    Map<String, Object> all(PersonFilterRequest filter) ;

    void delete(String id);

    Response<PersonResponse> createPerson (PersonAddRequest personAddRequest);

    Response<PersonResponse> updatePerson(String id, PersonUpdateRequest request);

    boolean isAdmin(String id);
}
