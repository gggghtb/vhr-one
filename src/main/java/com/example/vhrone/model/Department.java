package com.example.vhrone.model;

public class Department {
    private Integer id;
    private String name;

    // 你可以根据数据库表结构补充其他字段，但目前 id 和 name 就足够让查询工作了

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}