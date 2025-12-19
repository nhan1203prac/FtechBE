package com.ftech.qtht.controller;

import com.ftech.qtht.dto.request.PersonAddRequest;
import com.ftech.qtht.dto.request.PersonFilterRequest;
import com.ftech.qtht.service.PersonService;
import com.ftech.util.web.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.Parameter;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")

@RequiredArgsConstructor
public class PersonController {
    private final PersonService personService;

    @GetMapping("/all")
    public Response<?> all(@ModelAttribute PersonFilterRequest filter) {
        return Response.ok(personService.all(filter));
    }
    @PostMapping("")
    public Response<?> create (@Valid @RequestBody PersonAddRequest apiRequest) {
        return  Response.ok(personService.createPerson(apiRequest));
    }
    @DeleteMapping("/{id}")
    public Response<?> delete(@PathVariable String id) {
        personService.delete(id);
        return Response.ok();
    }


}
