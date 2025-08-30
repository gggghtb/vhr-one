package com.example.vhrone.service;

import com.example.vhrone.model.Employee;

import java.util.Date;
import java.util.List;

public interface EmployeeService {

    /**
     * 根据分页和关键字查询员工
     * @param page 起始页
     * @param size 每页条数
     * @param keywords 搜索关键词
     * @param politicId 政治面貌ID
     * @param nationId 民族ID
     * @param posId 职位ID
     * @param joblevelId 职称ID
     * @param engageForm 聘用形式
     * @param departmentId 部门ID
     * @param beginDateScope 入职日期范围
     * @return 员工列表
     */
    List<Employee> getEmployeeByPage(Integer page, Integer size, String keywords,
                                     Long politicId, Long nationId, Long posId,
                                     Long joblevelId, String engageForm, Long departmentId,
                                     Date beginDateScope);

    /**
     * 获取符合条件的员工总数
     * @param keywords 搜索关键词
     * @param politicId 政治面貌ID
     * @param nationId 民族ID
     * @param posId 职位ID
     * @param joblevelId 职称ID
     * @param engageForm 聘用形式
     * @param departmentId 部门ID
     * @param beginDateScope 入职日期范围
     * @return 记录总数
     */
    Long getCountByKeywords(String keywords, Long politicId, Long nationId,
                            Long posId, Long joblevelId, String engageForm,
                            Long departmentId, Date beginDateScope);
}