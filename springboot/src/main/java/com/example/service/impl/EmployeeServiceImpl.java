package com.example.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Constants;
import com.example.common.enums.LevelEnum;
import com.example.common.enums.ResultCodeEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Employee;
import com.example.entity.Notice;
import com.example.exception.CustomException;
import com.example.mapper.EmployeeMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 员工服务类
 */
@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements com.example.service.EmployeeService {


    @Resource
    private EmployeeMapper employeeMapper;

    /**
     * 新增员工
     */
    public void add(Employee employee) {
        Employee dbEmployee = lambdaQuery()
                .eq(Employee::getUsername, employee.getUsername())
                .one();
        if (ObjectUtil.isNotEmpty(dbEmployee)) {
            throw new CustomException(ResultCodeEnum.USER_EXIST_ERROR);
        }
        if (ObjectUtil.isEmpty(employee.getPassword())) {
            employee.setPassword(Constants.USER_DEFAULT_PASSWORD);
        }
        if (ObjectUtil.isEmpty(employee.getName())) {
            employee.setName(employee.getUsername());
        }
        if (ObjectUtil.isEmpty(employee.getLevel())) {
             employee.setLevel(LevelEnum.EMPLOYEE.level);
        }

        employee.setRole(RoleEnum.USER.name());

        this.save(employee);
    }



    /**
     * 分页查询员工
     */
    public IPage<Employee> page(Employee employee, Integer pageNum, Integer pageSize) {

        Page<Employee> page = new Page<>(pageNum, pageSize);  // 创建MP Page对象

        LambdaQueryWrapper<Employee> wrapper = new LambdaQueryWrapper<>();
        // 示例条件：同上
        if (StringUtils.hasText(employee.getUsername())) {
            wrapper.like(Employee::getUsername, employee.getUsername());
        }
        // 添加排序：wrapper.orderByDesc(Notice::getCreateTime);  // 假设有createTime字段

        return baseMapper.selectPage(page, wrapper);  // 或 this.page(page, wrapper);
    }


    /**
     * 登录
     */
    public Account login(Account account) {
        Employee dbEmployee = lambdaQuery()
                .eq(Employee::getUsername, account.getUsername())
                .one();
        if (ObjectUtil.isNull(dbEmployee)) {
            throw new CustomException(ResultCodeEnum.USER_NOT_EXIST_ERROR);
        }
        if (!account.getPassword().equals(dbEmployee.getPassword())) {
            throw new CustomException(ResultCodeEnum.USER_ACCOUNT_ERROR);
        }
        // 生成token
        String tokenData = dbEmployee.getId() + "-" + RoleEnum.USER.name();
        String token = TokenUtils.createToken(tokenData, dbEmployee.getPassword());
        dbEmployee.setToken(token);
        return dbEmployee;
    }

    /**
     * 注册
     */
    public void register(Account account) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(account, employee);
        add(employee);
    }

    /**
     * 修改密码
     */
    public void updatePassword(Account account) {
        Employee dbEmployee = lambdaQuery()
                .eq(Employee::getUsername, account.getUsername())
                .one();
        if (ObjectUtil.isNull(dbEmployee)) {
            throw new CustomException(ResultCodeEnum.USER_NOT_EXIST_ERROR);
        }
        if (!account.getPassword().equals(dbEmployee.getPassword())) {
            throw new CustomException(ResultCodeEnum.PARAM_PASSWORD_ERROR);
        }
        dbEmployee.setPassword(account.getNewPassword());
        this.updateById(dbEmployee);
    }




    /**
     * 统计每个部门多少员工
     */
//    public List<Map<String, Object>> selectDepartmentStats() {
//        return employeeMapper.selectDepartmentStats();
//    }

    public List<Employee> selectAll(Employee employee) {
        List<Employee> list = lambdaQuery()
                .like(employee.getUsername() != null, Employee::getUsername, employee.getUsername())
                .like(employee.getName() != null, Employee::getName, employee.getName())
                .eq(employee.getRole() != null, Employee::getRole, employee.getRole())
                .eq(employee.getLevel() != null, Employee::getLevel, employee.getLevel())
                .list();
        return  list;
    }

    public List<Map<String, Object>> selectDepartmentStats(){
        return employeeMapper.selectDepartmentStats();
    }
}