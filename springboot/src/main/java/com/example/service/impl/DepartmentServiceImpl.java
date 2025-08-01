package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.Department;
import com.example.entity.Employee;
import com.example.entity.Notice;
import com.example.mapper.DepartmentMapper;
import com.example.service.DepartmentService;
import com.example.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 部门信息表 服务实现类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {


    @Resource
    EmployeeService employeeService;
    @Override
    public IPage<Department> page(Department department, Integer pageNum, Integer pageSize) {
        Page<Department> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Department> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(department.getName())) {
            wrapper.like(Department::getName, department.getName());
        }
        Page<Department> departmentPage = baseMapper.selectPage(page, wrapper);
//        找到所有为主管的员工
        LambdaQueryWrapper<Employee> employeeWrapper = new LambdaQueryWrapper<>();
        employeeWrapper.eq(Employee::getLevel, "主管");
        List<Employee> supervisors = employeeService.list(employeeWrapper);

        departmentPage.getRecords().forEach((d) -> {
//            遍历主管，如果id相同，则设置名称
            supervisors.forEach(supervisor -> {
                if (supervisor.getDepartmentId().equals(d.getId())) {
                    d.setEmployeeName(supervisor.getUsername());
                }
            });
        });
        return departmentPage;
    }
}
