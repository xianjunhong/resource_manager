package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Salary;
import org.springframework.stereotype.Service;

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