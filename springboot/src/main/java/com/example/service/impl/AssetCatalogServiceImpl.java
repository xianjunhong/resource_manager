package com.example.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.common.enums.ApplyEnum;
import com.example.common.enums.ResultCodeEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.AssetAllocation;
import com.example.entity.AssetCatalog;
import com.example.entity.Employee;
import com.example.mapper.AssetCatalogMapper;
import com.example.service.AssetAllocationService;
import com.example.service.AssetCatalogService;
import com.example.utils.TokenUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 所有资产 服务实现类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Service
public class AssetCatalogServiceImpl extends ServiceImpl<AssetCatalogMapper, AssetCatalog> implements AssetCatalogService {

    @Resource
    private AssetCatalogService assetCatalogService;
    @Resource
    private AssetAllocationService assetAllocationService;
    public IPage<AssetCatalog> selectPage(AssetCatalog assetInventory, Integer pageNum, Integer pageSize){
        Page<AssetCatalog> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<AssetCatalog> wrapper = new LambdaQueryWrapper<>();
        if(ObjectUtil.isNotEmpty(assetInventory.getName())){
            wrapper.like(AssetCatalog::getName, assetInventory.getName());
        }
        return baseMapper.selectPage(page, wrapper);
    }

    @Override
    public void updateAssetNumById(AssetCatalog assetCatalog) {
        Integer num = assetCatalog.getNum();
        Integer currentNum = assetCatalogService.getById(assetCatalog.getId()).getNum();
        if (currentNum < num) {
            throw new RuntimeException(ResultCodeEnum.Asset_Number_Error.msg);
        }
        assetCatalog.setNum(currentNum -  num);
        assetCatalogService.updateById(assetCatalog);

//        更新完以后再往资产表里加一条信息

        Account currentUser = TokenUtils.getCurrentUser();
        if(currentUser.getRole().equals(RoleEnum.USER.name()))
        {

            Employee employee = (Employee)currentUser;
            AssetAllocation assetAllocation = new AssetAllocation();
            assetAllocation.setEmployeeId(employee.getId());
            assetAllocation.setAssetId(assetCatalog.getId());
            assetAllocation.setTime(DateUtil.parseLocalDateTime(DateUtil.now()));
            assetAllocation.setStatus(ApplyEnum.HEADER_PENDING.status);
            assetAllocation.setNum(num);
            assetAllocationService.save(assetAllocation);

        }

    }
}
