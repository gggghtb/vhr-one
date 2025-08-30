package com.example.vhrone.controller.system.config;

import com.example.vhrone.model.Menu;
import com.example.vhrone.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/config") // <-- 只修改这里
public class MenuController { // <-- 这里保持不变

    @Autowired
    MenuService menuService;

    @GetMapping("/sysmenu") // <-- 和这里
    public List<Menu> getMenusByHrId() {
        return menuService.getMenusByHrId();
    }
}