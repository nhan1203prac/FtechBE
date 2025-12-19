package com.ftech.qtht.dto.request;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonAddRequest {

    private String id;

    private String code;

    private String name;

    private String shortName;

    private Boolean activated;

    private LocalDate dob;

    private  String phone;

    private String jobTitle;

    private Boolean isAdmin = false;

    private String address;

    private String email;

    private String description;

    private String gender;

}
