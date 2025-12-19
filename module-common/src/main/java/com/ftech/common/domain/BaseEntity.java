package com.ftech.common.domain;

import com.ftech.common.helper.SystemUtils;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    @Id
    @Column(name = "id", length = 36)
    private String id;

    @Column(name = "created_by", length = 50, updatable = false)
    @CreatedBy
    private String createdBy;

    @Column(name = "created_date", updatable = false)
    @CreatedDate
    private LocalDateTime createdDate;

    @Column(name = "updated_by", length = 50)
    @LastModifiedBy
    private String updatedBy;

    @Column(name = "updated_date")
    @LastModifiedDate
    private LocalDateTime updatedDate;

    @Column(name = "is_delete")
    private Boolean isDelete;


    @PrePersist
    protected void prePersist() {
        if (createdDate == null) {
            createdDate = SystemUtils.getCurrentDateTime();
        }
//        if (createdBy == null || createdBy.isEmpty()) {
//            createdBy = SystemUtils.getCurrentUsername();
//        }
        // Có thể generate ID nếu chưa có
        if (id == null || id.isEmpty()) {
            id = java.util.UUID.randomUUID().toString();
        }
    }

//    @PreUpdate
//    protected void preUpdate() {
//        updatedDate = SystemUtils.getCurrentDateTime();
//        updatedBy = SystemUtils.getCurrentUsername();
//    }
}
