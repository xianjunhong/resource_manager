package com.example.mapper;

import com.example.entity.Employee;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 员工信息表 Mapper 接口
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {
    List<Map<String, Object>> selectDepartmentStats();
}
