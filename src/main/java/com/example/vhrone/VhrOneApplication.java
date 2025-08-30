package com.example.vhrone;

import org.mybatis.spring.annotation.MapperScan; // 确保导入这个类
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.vhrone.mapper") // <-- 添加这一行注解
public class VhrOneApplication {

    public static void main(String[] args) {
        SpringApplication.run(VhrOneApplication.class, args);
    }

}