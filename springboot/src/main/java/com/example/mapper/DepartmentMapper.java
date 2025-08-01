package com.example.mapper;

import com.example.entity.Department;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 部门信息表 Mapper 接口
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Mapper
public interface DepartmentMapper extends BaseMapper<Department> {

}
