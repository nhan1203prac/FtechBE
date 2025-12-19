package com.ftech.qtht.repository;

import com.ftech.qtht.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, String> {
    List<Menu> findByCodeIn(List<String> codes);
}
