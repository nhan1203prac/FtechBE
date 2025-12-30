package com.ftech.qtht.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PersonUpdateRequest {

    private String code;
    private LocalDate dob;
    private String address;
    private String description;
    private Boolean isAdmin;
    private Boolean activated;
    private String email;
    private String jobTitle;
    private String gender;
}
