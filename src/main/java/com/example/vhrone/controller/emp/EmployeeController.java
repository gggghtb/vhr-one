package com.example.vhrone.controller.emp; // 确认包名是这个

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// 导入你的 Employee 和 EmployeeService 类
import com.example.vhrone.model.Employee;
import com.example.vhrone.service.EmployeeService;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee/basic")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    // 后续的方法代码将写在这里...
    @GetMapping(value = "/emp", produces = "application/json;charset=utf-8")
    public Map<String, Object> getEmployeeByPage(@RequestParam(defaultValue = "1") Integer page,
                                                 @RequestParam(defaultValue = "10") Integer size,
                                                 String keywords, Long politicId, Long nationId, Long posId,
                                                 Long joblevelId, String engageForm, Long departmentId,
                                                 @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date beginDateScope) {

        // 这里的 EmployeeService 实现需要你自己根据项目情况完成
        List<Employee> employeeByPage = employeeService.getEmployeeByPage(page, size, keywords, politicId, nationId, posId, joblevelId, engageForm, departmentId, beginDateScope);
        Long count = employeeService.getCountByKeywords(keywords, politicId, nationId, posId, joblevelId, engageForm, departmentId, beginDateScope);

        Map<String, Object> map = new HashMap<>();
        map.put("emps", employeeByPage);
        map.put("count", count);
        return map;
    }

}