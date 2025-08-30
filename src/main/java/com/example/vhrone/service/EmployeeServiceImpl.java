package com.example.vhrone.service;

import com.example.vhrone.mapper.EmployeeMapper;
import com.example.vhrone.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    // 使用 @Autowired 将 EmployeeMapper 注入进来
    @Autowired
    EmployeeMapper employeeMapper;

    @Override
    public List<Employee> getEmployeeByPage(Integer page, Integer size, String keywords,
                                            Long politicId, Long nationId, Long posId,
                                            Long joblevelId, String engageForm, Long departmentId,
                                            Date beginDateScope) {
        // 前端传来的页码是从 1 开始的，我们需要转换成数据库 LIMIT 子句需要的起始索引
        if (page != null && size != null) {
            page = (page - 1) * size;
        }
        return employeeMapper.getEmployeeByPage(page, size, keywords, politicId, nationId, posId,
                joblevelId, engageForm, departmentId, beginDateScope);
    }

    @Override
    public Long getCountByKeywords(String keywords, Long politicId, Long nationId,
                                   Long posId, Long joblevelId, String engageForm,
                                   Long departmentId, Date beginDateScope) {
        return employeeMapper.getCountByKeywords(keywords, politicId, nationId, posId,
                joblevelId, engageForm, departmentId, beginDateScope);
    }
}