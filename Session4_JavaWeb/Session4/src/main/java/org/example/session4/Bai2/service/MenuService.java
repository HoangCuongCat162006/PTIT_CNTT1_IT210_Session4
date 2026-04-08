package org.example.session4.Bai2.service;

import org.example.session4.Bai2.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MenuService {

    private final MenuRepository menuRepository;

    @Autowired
    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public String getMenuByCategory(String category) {
        return menuRepository.getMenuByCategory(category);
    }
}