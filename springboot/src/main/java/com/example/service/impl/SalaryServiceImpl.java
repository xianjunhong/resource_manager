package com.example.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.enums.RoleEnum;
import com.example.entity.*;
import com.example.mapper.SalaryMapper;
import com.example.service.DepartmentService;
import com.example.service.EmployeeService;
import com.example.service.SalaryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 薪资信息表 服务实现类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Service
public class SalaryServiceImpl extends ServiceImpl<SalaryMapper, Salary> implements SalaryService {

    @Resource
    private EmployeeService employeeService;
    @Resource
    private DepartmentService departmentService;

    /**
     * 分页查询薪资
     */
    public IPage<Salary> selectPage(Salary salary, Integer pageNum, Integer pageSize) {
        Page<Salary> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Salary> wrapper = new LambdaQueryWrapper<>();
        if(ObjectUtil.isNotEmpty(salary.getEmployeeId())){
            wrapper.like(Salary::getEmployeeId, salary.getEmployeeId());
        }
        Page<Salary> salaryPage = baseMapper.selectPage(page, wrapper);
        salaryPage.getRecords().forEach(item -> {
//            获取员工名字
            Employee employee = employeeService.getById(item.getEmployeeId());

            Department department = departmentService.getById(employee.getDepartmentId());
            item.setEmployeeName(employee.getUsername());
            if(ObjectUtil.isNotEmpty( department)) item.setDepartmentName(department.getName());

        });
        return salaryPage;
    }
}
