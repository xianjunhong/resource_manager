package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Financial;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface FinancialService extends IService<Financial> {


    /**
     * 统计每个部门的支出情况
     */
    public List<Map<String, Object>> selectDepartmentStats();

    IPage<Financial> selectPage(Financial financial, Integer pageNum, Integer pageSize);
}