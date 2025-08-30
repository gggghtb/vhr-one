package com.example.vhrone.model; // 确认包名正确

public class Role {
    private Integer id;
    private String name;
    private String nameZh;

    // 省略 getter 和 setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNameZh() { return nameZh; }
    public void setNameZh(String nameZh) { this.nameZh = nameZh; }
}