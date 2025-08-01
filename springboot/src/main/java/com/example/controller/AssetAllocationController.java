package com.example.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.common.enums.ApplyEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.AssetAllocation;
import com.example.entity.AssetInfo;
import com.example.service.AssetAllocationService;
import com.example.utils.TokenUtils;
import com.example.vo.AssetAllocationVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 资产信息 前端控制器
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@RestController
@RequestMapping("/asset_allocation")
public class AssetAllocationController {

    @Resource
    private AssetAllocationService assetAllocationService;
    @PostMapping("/add")
    public Result add(@RequestBody AssetAllocation assetInventory){
        assetAllocationService.save(assetInventory);
        return Result.success();
    }
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        assetAllocationService.removeById(id);
        return Result.success();
    }
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){
        assetAllocationService.removeByIds(ids);
        return Result.success();
    }
    @PutMapping("/update")
    public Result update(@RequestBody AssetAllocation assetInventory){
        assetAllocationService.updateById(assetInventory);
        return Result.success();
    }
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){
        return Result.success(assetAllocationService.getById(id));
    }
    @GetMapping("/selectAll")
    public Result selectAll(AssetAllocation assetAllocation){
        return Result.success(assetAllocationService.list());
    }
    @GetMapping("/selectPage")
    public Result selectPage(AssetAllocation assetAllocation,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<AssetAllocation> page = assetAllocationService.selectPage(assetAllocation,pageNum, pageSize);
        return Result.success(page);
    }

    //    同意申请
    @PutMapping("/approveApply")
    public Result approveApply(@RequestBody AssetAllocation assetAllocation) {


        assetAllocationService.approveApply(assetAllocation);
        return Result.success();
    }
    //    拒绝申请
    @PutMapping("/rejectApply")
    public Result rejectApply(@RequestBody AssetAllocation assetAllocation) {

        assetAllocationService.rejectApply(assetAllocation);
        return Result.success();

    }



    //    申请资产的云词表
    @GetMapping("/wordCloudStats")
    public Result selectWordCloudStats() {
        List<Map<String, Object>> stats = assetAllocationService.selectWordCloudStats();
        return Result.success(stats);
    }

    //    这是资产记录的页面，员工、管理员、主管都可以看
    @GetMapping("/selectPageWithRecord")
    public Result selectPageWithRecord( AssetAllocation assetAllocation,
                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<AssetAllocationVo> page = assetAllocationService.selectPageWithRecord(assetAllocation, pageNum, pageSize);
        return Result.success(page);
    }

    //    管理员和主管获得审批列表
    @GetMapping("/selectPageWithApply")
    public Result selectPageWithApply( AssetAllocation assetAllocation,
                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<AssetAllocationVo> page = assetAllocationService.selectPageWithApply(assetAllocation, pageNum, pageSize);
        return Result.success(page);
    }

}
