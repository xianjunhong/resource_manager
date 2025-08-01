package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.enums.ResultCodeEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Employee;
import com.example.entity.Salary;
import com.example.exception.CustomException;
import com.example.mapper.EmployeeMapper;
import com.example.mapper.SalaryMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 薪资服务类
 */
@Service
public interface SalaryService extends IService<Salary> {





    /**
     * 分页查询薪资
     */
    IPage<Salary> selectPage(Salary salary, Integer pageNum, Integer pageSize);
}