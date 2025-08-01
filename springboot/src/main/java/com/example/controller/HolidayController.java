package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.common.enums.ApplyEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Holiday;
import com.example.service.HolidayService;
import com.example.service.impl.HolidayServiceImpl;
import com.example.utils.TokenUtils;
import com.example.vo.HolidayVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 请假审批控制器
 */
@RestController
@RequestMapping("/holiday")
public class HolidayController {

    @Resource
    private HolidayService holidayService;

    /**
     * 新增请假记录,加入状态和用户id
     */
    @PostMapping("/add")
    public Result add(@RequestBody Holiday holiday) {
        holidayService.add(holiday);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        holidayService.removeById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        holidayService.removeBatchByIds(ids);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Holiday holiday) {
        holidayService.updateById(holiday);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Holiday holiday = holidayService.getById(id);
        return Result.success(holiday);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Holiday holiday) {
        List<Holiday> list = holidayService.list();
        return Result.success(list);
    }


    /**
     * 分页查询
     */
    @GetMapping("/selectPageWithRecord")
    public Result selectPageWithRecord(Holiday holiday,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<HolidayVo> page = holidayService.selectPageWithRecord(holiday, pageNum, pageSize);
        return Result.success(page);
    }
    /**
     * 分页查询
     */
    @GetMapping("/selectPageWithApply")
    public Result selectPageWithApply(Holiday holiday,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<HolidayVo> page = holidayService.selectPageWithApply(holiday, pageNum, pageSize);
        return Result.success(page);
    }



    @PutMapping("/approveApply")
    public Result approveApply(@RequestBody Holiday holiday) {

            holidayService.approveApply(holiday);
        return Result.success();
    }
    @PutMapping("/rejectApply")
    public Result rejectApply(@RequestBody Holiday holiday) {

        return Result.success();

    }
}