package org.example.session4.Bai2.controller;

import org.example.session4.Bai2.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MenuController {

    private final MenuService menuService;

    @Autowired
    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    // URL lỗi 400 ban đầu:
    // /bai2/menu
    // public String getMenu(@RequestParam("category") String category)

    // Bản đã sửa đúng yêu cầu đề
    @GetMapping("/bai2/menu")
    @ResponseBody
    public String getMenu(
            @RequestParam(value = "category", required = false, defaultValue = "chay") String category) {
        return menuService.getMenuByCategory(category);
    }
}