package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.AssetAllocation;
import com.example.vo.AssetAllocationVo;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 资产信息 服务类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
public interface AssetAllocationService extends IService<AssetAllocation> {

    IPage<AssetAllocation> selectPage(AssetAllocation assetAllocation, Integer pageNum, Integer pageSize);

    Page<AssetAllocationVo> selectPageWithApply(AssetAllocation assetAllocation, Integer pageNum, Integer pageSize);


    List<Map<String, Object>> selectWordCloudStats();

    Page<AssetAllocationVo> selectPageWithRecord(AssetAllocation assetAllocation, Integer pageNum, Integer pageSize);

    void approveApply(AssetAllocation assetAllocation);

    void rejectApply(AssetAllocation assetAllocation);
}
