package com.ftech.qtht.dto.request;

import com.ftech.common.model.PagingBase;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonFilterRequest extends PagingBase {
    private String keyword;
    private Boolean activated;
    private String gender;
    private LocalDate dob;
    private String jobTitle;
    private Boolean isAdmin;

}
