package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.AssetCatalog;

/**
 * <p>
 * 所有资产 服务类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
public interface AssetCatalogService extends IService<AssetCatalog> {
    IPage<AssetCatalog> selectPage(AssetCatalog assetInventory, Integer pageNum, Integer pageSize);

    void updateAssetNumById(AssetCatalog assetCatalog);
}
