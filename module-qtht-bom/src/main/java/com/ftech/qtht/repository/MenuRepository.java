package com.ftech.qtht.repository;

import com.ftech.qtht.entity.Menu;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MenuRepository extends JpaRepository<Menu, String> {
    List<Menu> findByCodeIn(List<String> codes);
    boolean existsByCode(@NotBlank(message = "menu.code.not_blank") String code);
}
