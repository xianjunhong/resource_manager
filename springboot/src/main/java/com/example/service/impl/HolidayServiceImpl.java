package com.example.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.enums.ApplyEnum;
import com.example.common.enums.LevelEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Employee;
import com.example.entity.Holiday;
import com.example.mapper.EmployeeMapper;
import com.example.mapper.HolidayMapper;
import com.example.service.EmployeeService;
import com.example.service.HolidayService;
import com.example.utils.TokenUtils;
import com.example.vo.HolidayVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class HolidayServiceImpl extends ServiceImpl<HolidayMapper, Holiday> implements HolidayService {

    @Resource
    private HolidayMapper holidayMapper;
    @Resource
    private EmployeeService employeeService;

    /**
     * 新增请假记录
     */
    public void add(Holiday holiday) {
        Account currentUser = TokenUtils.getCurrentUser();
        Employee employee = employeeService.getById(currentUser.getId());
        holiday.setEmployeeId(employee.getId());
        holiday.setStatus(ApplyEnum.HEADER_PENDING.status);
        this.save(holiday);
    }


    /**
     * 审批页面，包含员工和部门名称
     */


    @Override
    public Page<HolidayVo> selectPageWithApply(Holiday holiday, Integer pageNum, Integer pageSize) {
        Page<HolidayVo> voPage = new Page<>(pageNum, pageSize);
        Account currentUser = TokenUtils.getCurrentUser();  // 假设有 TokenUtils
        if (currentUser == null) {
            return voPage.setRecords(Collections.emptyList());
        }

        Integer departmentId = null;  // 默认 null
        Integer employeeId = null;    // 默认 null
        String status = null;  // 示例，从传入对象取；可调整

        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            Employee employee = employeeService.getById(currentUser.getId());
            if (employee == null) {
                return voPage.setRecords(Collections.emptyList());
            }

            if (employee.getLevel().equals(LevelEnum.HEADER.level)) {
                departmentId = employee.getDepartmentId();  // 主管：过滤部门
                status = ApplyEnum.HEADER_PENDING.status;
            }
        } else if (currentUser.getRole().equals(RoleEnum.ADMIN.name())) {
            // 管理员：查所有（可添加固定 status，如 "pending"）

            status = ApplyEnum.ADMIN_PENDING.status;

        } else {
            return voPage.setRecords(Collections.emptyList());
        }

        // 调用 Mapper
        return baseMapper.selectHolidayVo(voPage, departmentId, employeeId, status);
    }

    @Override
    public void approveApply(Holiday holiday) {

        Account currentUser = TokenUtils.getCurrentUser();
//        如果当前用户是主管，则把状态改为待管理员审核
        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            holiday.setStatus(ApplyEnum.ADMIN_PENDING.status);
        } else {
            holiday.setStatus(ApplyEnum.ADMIN_APPROVED.status);
        }
        this.updateById(holiday);
    }

    @Override
    public void rejectApply(Holiday holiday) {
        Account currentUser = TokenUtils.getCurrentUser();
//        如果当前用户是主管，则把状态改为待管理员审核
        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            holiday.setStatus(ApplyEnum.HEADER_REJECTED.status);
        } else {
            holiday.setStatus(ApplyEnum.ADMIN_REJECTED.status);
        }

        this.updateById(holiday);

    }

    /**
     * 分页查询，请假记录
     * 如果是user，则只能看到自己的请假记录，
     * 如果是管理员，则可以看到所有请假记录
     */
    @Override
    public Page<HolidayVo> selectPageWithRecord(Holiday holiday, Integer pageNum, Integer pageSize) {

        Page<HolidayVo> voPage = new Page<>(pageNum, pageSize);
        Account currentUser = TokenUtils.getCurrentUser();  // 假设有 TokenUtils
        if (currentUser == null) {
            return voPage.setRecords(Collections.emptyList());
        }

        Integer departmentId = null;  // 默认 null
        Integer employeeId = null;    // 默认 null
        String status = null;  // 示例，从传入对象取；可调整

        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            Employee employee = employeeService.getById(currentUser.getId());
            if (employee == null) {
                return voPage.setRecords(Collections.emptyList());
            }
            employeeId = employee.getId();
        }

        // 调用 Mapper
        return baseMapper.selectHolidayVo(voPage, departmentId, employeeId, status);
    }

    /**
     * 分页查询，请假申请
     * 如果是主管，则可以看到当前部门的审批记录，
     *
     * 如果是管理员，则可以看到所有主管审批通过的记录
     */

}