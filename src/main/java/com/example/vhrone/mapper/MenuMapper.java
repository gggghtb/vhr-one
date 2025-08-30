package com.example.vhrone.mapper; // 请确保这里的包名和您自己的项目结构一致

import com.example.vhrone.model.Menu;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper // 这个注解非常重要，它告诉 Spring Boot 这是一个 MyBatis 的 Mapper 接口
public interface MenuMapper {

    /**
     * 获取所有菜单及其对应的角色
     * @return 菜单列表
     */
    List<Menu> getAllMenu();
    List<Menu> getMenusByHrId(Long hrId);
}