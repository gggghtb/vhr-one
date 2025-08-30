package com.example.vhrone.config;

import com.example.vhrone.model.Menu;
import com.example.vhrone.model.Role;
import com.example.vhrone.service.MenuService;
import jakarta.servlet.http.HttpServletRequest; // 为 Spring Boot 3+ 使用 jakarta 导入
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Collection;
import java.util.List;

@Component
public class CustomMetadataSource implements FilterInvocationSecurityMetadataSource {

    @Autowired
    MenuService menuService;

    AntPathMatcher antPathMatcher = new AntPathMatcher();

    @Override
    public Collection<ConfigAttribute> getAttributes(Object object) throws IllegalArgumentException {
        // 在新配置中，传入的对象是 HttpServletRequest，我们直接从中获取请求 URI
        String requestUrl = ((HttpServletRequest) object).getRequestURI();

        List<Menu> allMenu = menuService.getAllMenu();
        for (Menu menu : allMenu) {
            if (antPathMatcher.match(menu.getPath(), requestUrl) && menu.getRoles() != null && !menu.getRoles().isEmpty()) {
                List<Role> roles = menu.getRoles();
                String[] values = new String[roles.size()];
                for (int i = 0; i < roles.size(); i++) {
                    values[i] = roles.get(i).getName();
                }
                return SecurityConfig.createList(values);
            }
        }
        // 如果 URL 不匹配任何菜单，默认需要登录才能访问
        return SecurityConfig.createList("ROLE_LOGIN");
    }

    @Override
    public Collection<ConfigAttribute> getAllConfigAttributes() {
        return null;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        // 为了完全兼容，我们需要让它同时支持新旧两种类型的对象
        return FilterInvocation.class.isAssignableFrom(clazz) || HttpServletRequest.class.isAssignableFrom(clazz);
    }
}