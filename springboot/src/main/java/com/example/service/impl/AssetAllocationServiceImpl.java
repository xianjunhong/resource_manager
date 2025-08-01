package com.example.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.enums.ApplyEnum;
import com.example.common.enums.LevelEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.*;
import com.example.mapper.AssetAllocationMapper;
import com.example.service.AssetAllocationService;
import com.example.service.EmployeeService;
import com.example.utils.TokenUtils;
import com.example.vo.AssetAllocationVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 资产信息 服务实现类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Service
public class AssetAllocationServiceImpl extends ServiceImpl<AssetAllocationMapper, AssetAllocation> implements AssetAllocationService {


    @Resource
    EmployeeService employeeService;
    @Resource
    AssetAllocationMapper assetAllocationMapper;
    @Override
    public IPage<AssetAllocation> selectPage(AssetAllocation assetAllocation, Integer pageNum, Integer pageSize) {
        Page<AssetAllocation> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<AssetAllocation> wrapper = new LambdaQueryWrapper<>();
//        if(ObjectUtil.isNotEmpty(AssetAllocation.getName())){
//            wrapper.like(AssetCatalog::getName, AssetAllocation.getName());
//        }
        return baseMapper.selectPage(page, wrapper);
    }



//    这是资产的审批的页面，普通员工看不到这个页面
    @Override
    public Page<AssetAllocationVo> selectPageWithApply(AssetAllocation assetAllocation, Integer pageNum, Integer pageSize) {
        Page<AssetAllocationVo> page = new Page<>(pageNum, pageSize);
        Account currentUser = TokenUtils.getCurrentUser();
        if (currentUser == null) {
            return page.setRecords(Collections.emptyList());
        }
        // 根据角色构建查询
        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            // 获取当前用户的员工信息
            Employee employee = employeeService.getById(currentUser.getId());
            if (employee == null) {
                return page.setRecords(Collections.emptyList());
            }
            // 如果是主管，则可以看到当前部门的申请记录（用自定义 SQL，并传入 status和departmentId）
            if (employee.getLevel().equals(LevelEnum.HEADER.level)) {
                Integer departmentId = employee.getDepartmentId();  // 假设 employee 有 getDepartmentId()
                if (departmentId == null) {
                    return page.setRecords(Collections.emptyList());  // 无部门，返回空
                }
                // 调用自定义 SQL 的 Mapper 方法（带分页和 status）
                return assetAllocationMapper.selectAssetAllocationVo(page, departmentId,null, ApplyEnum.HEADER_PENDING.status);
            }
        } else if (currentUser.getRole().equals(RoleEnum.ADMIN.name())) {
            // 管理员：可以看到所有主管审批通过的记录（ status = ApplyEnum.ADMIN_PENDING.status）

            return baseMapper.selectAssetAllocationVo(page, null,null, ApplyEnum.ADMIN_PENDING.status);
        }
            // 其他角色：返回空或抛异常（根据业务）
            return page.setRecords(Collections.emptyList());
    }

    public List<Map<String, Object>> selectWordCloudStats() {
        return assetAllocationMapper.selectWordCloudStats();
    }

    @Override
    public Page<AssetAllocationVo> selectPageWithRecord(AssetAllocation assetAllocation, Integer pageNum, Integer pageSize) {
        Page<AssetAllocationVo> page = new Page<>(pageNum, pageSize);

        Account currentUser = TokenUtils.getCurrentUser();
        if (currentUser.getRole().equals(RoleEnum.USER.name())) {
            Employee employee = employeeService.getById(currentUser.getId());
//

                return baseMapper.selectAssetAllocationVo(page, null, employee.getId(), null);
            }

            // 管理员：可以看到所有资产记录

            return baseMapper.selectAssetAllocationVo(page, null, null, null);


    }

    @Override
    public void approveApply(AssetAllocation assetAllocation) {
        Account currentUser = TokenUtils.getCurrentUser();
//        如果当前用户是主管，则把状态改为待管理员审核
        if(currentUser.getRole().equals(RoleEnum.USER.name()))
        {
            assetAllocation.setStatus(ApplyEnum.ADMIN_PENDING.status);
        }
        else{
            assetAllocation.setStatus(ApplyEnum.ADMIN_APPROVED.status);
        }
        this.updateById(assetAllocation);
    }

    @Override
    public void rejectApply(AssetAllocation assetAllocation) {
        Account currentUser = TokenUtils.getCurrentUser();
//        如果当前用户是主管，则把状态改为待管理员审核
        if(currentUser.getRole().equals(RoleEnum.USER.name()))
        {
            assetAllocation.setStatus(ApplyEnum.HEADER_REJECTED.status);
        }
        else{
            assetAllocation.setStatus(ApplyEnum.ADMIN_REJECTED.status);
        }

        this.updateById(assetAllocation);
    }


}
