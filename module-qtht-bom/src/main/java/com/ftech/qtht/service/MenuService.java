package com.ftech.qtht.service;

import com.ftech.qtht.entity.Menu;
import java.util.List;

public interface MenuService {
    List<Menu> getMenusForUser(String username);
}
