package com.ftech.qtht.repository;

import com.ftech.qtht.entity.Organization;
import com.ftech.qtht.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, String>, JpaSpecificationExecutor<Organization> {

    Boolean existsByCode (String code);
    Boolean existsByTaxCode (String taxCode);
    Optional<Organization> findByCode (String code);
    Optional<Organization> findByIdAndIsDeletedFalse(String id);

}
