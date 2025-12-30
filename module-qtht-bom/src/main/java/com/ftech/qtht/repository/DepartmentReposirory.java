package com.ftech.qtht.repository;

import com.ftech.qtht.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentReposirory extends JpaRepository<Department, String>, JpaSpecificationExecutor<Department> {
        Optional<Department> findByIdAndIsDeletedFalse(String id);
}
