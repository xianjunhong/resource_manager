package com.example.controller;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.common.Result;
import com.example.common.enums.ApplyEnum;
import com.example.common.enums.ResultCodeEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.*;
import com.example.service.AssetAllocationService;
import com.example.service.AssetCatalogService;
import com.example.utils.TokenUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 所有资产 前端控制器
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@RestController
@RequestMapping("/asset_catalog")
public class AssetCatalogController {

    @Resource
    private AssetCatalogService assetCatalogService;
    @Resource
    private AssetAllocationService assetAllocationService;
    @PostMapping("/add")
    public Result add(@RequestBody AssetCatalog assetInventory){
        assetCatalogService.save(assetInventory);
        return Result.success();
    }
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        assetCatalogService.removeById(id);
        return Result.success();
    }
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){
        assetCatalogService.removeByIds(ids);
        return Result.success();
    }
    @PutMapping("/update")
    public Result update(@RequestBody AssetCatalog assetInventory){
        assetCatalogService.updateById(assetInventory);
        return Result.success();
    }
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){
        return Result.success(assetCatalogService.getById(id));
    }
    @GetMapping("/selectAll")
    public Result selectAll(AssetCatalog assetCatalog){
        return Result.success(assetCatalogService.list());
    }
    @GetMapping("/selectPage")
    public Result selectPage(AssetCatalog assetCatalog,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<AssetCatalog> page = assetCatalogService.selectPage(assetCatalog,pageNum, pageSize);
        return Result.success(page);
    }

    @PutMapping("/applyAssetNum")
    public Result updateAssetNumById(@RequestBody AssetCatalog assetCatalog) {

        assetCatalogService.updateAssetNumById(assetCatalog);
        return Result.success();
    }



}
