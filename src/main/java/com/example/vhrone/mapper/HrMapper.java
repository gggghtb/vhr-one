package com.example.vhrone.mapper;

import com.example.vhrone.model.Hr;
import com.example.vhrone.model.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HrMapper {

    Hr loadUserByUsername(@Param("username") String username);
    // 在 HrMapper.java 接口中添加
    List<Hr> getAllHrsExceptCurrentHr(Long id);

    List<Role> getHrRolesById(@Param("hrId") Long hrId);
}