package com.ftech.qtht.service;

import com.ftech.qtht.dto.request.MenuSaveRequest;
import com.ftech.qtht.entity.Menu;
import java.util.List;

public interface MenuService {
    List<Menu> getMenusForUser(String username);

    List<Menu> getAllMenus();
    Menu getById(String id);
    Menu create(MenuSaveRequest request);
    Menu update(MenuSaveRequest request);
    void delete(String id);
}
