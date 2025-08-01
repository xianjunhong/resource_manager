package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Financial;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface FinancialMapper extends BaseMapper<Financial> {


    /**
     * 统计每个部门的支出情况
     */
    List<Map<String, Object>> selectDepartmentStats();
}