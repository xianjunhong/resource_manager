package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.entity.Department;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 部门信息表 服务类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
public interface DepartmentService extends IService<Department> {
    IPage<Department> page(Department department, Integer pageNum, Integer pageSize);
}
