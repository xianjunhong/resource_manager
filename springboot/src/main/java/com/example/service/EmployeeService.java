package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Account;
import com.example.entity.Employee;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 员工信息表 服务类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
public interface EmployeeService extends IService<Employee> {

    void add(Employee employee);

    List<Employee> selectAll(Employee employee);

    void updatePassword(Account account);

    IPage<Employee> page(Employee employee, Integer pageNum, Integer pageSize);

    List<Map<String, Object>> selectDepartmentStats();
}
