package com.example.vhrone.service;

// 导入所有需要的类

import com.example.vhrone.mapper.HrMapper;
import com.example.vhrone.model.Hr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HrService implements UserDetailsService {

    @Autowired
    HrMapper hrMapper;

    @Override
    public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {
        Hr hr = hrMapper.loadUserByUsername(s);
        if (hr == null) {
            throw new UsernameNotFoundException("用户名不存在");
        }
        System.out.println("查询到的用户: " + hr.getUsername() + ", 角色: " + hr.getRoles());
        return hr;
    }

    public List<Hr> getAllHrsExceptCurrentHr() {
        // 通过 Spring Security 获取当前登录的用户，并拿到其 ID
        Long currentHrId = ((Hr) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        return hrMapper.getAllHrsExceptCurrentHr(currentHrId);
    }

}