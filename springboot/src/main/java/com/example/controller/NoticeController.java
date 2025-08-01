package com.example.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;  // MP的分页接口
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;  // MP的Page类
import com.example.common.Result;
import com.example.entity.Notice;
import com.example.service.NoticeService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

/**
 * 公告信息表前端操作接口
 **/
@RestController
@RequestMapping("/notice")
public class NoticeController {

    @Resource
    private NoticeService noticeService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Notice notice) {
        noticeService.save(notice);  // MP的save方法（IService提供）
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        noticeService.removeById(id);  // MP的removeById
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        noticeService.removeByIds(ids);  // MP的removeByIds
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Notice notice) {
        noticeService.updateById(notice);  // MP的updateById
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Notice notice = noticeService.getById(id);  // MP的getById
        return Result.success(notice);
    }

    /**
     * 查询所有（支持条件）
     */
    @GetMapping("/selectAll")
    public Result selectAll(Notice notice) {  // Notice作为条件参数
        List<Notice> list = noticeService.list(notice);  // 自定义list方法，支持条件
        return Result.success(list);
    }

    /**
     * 分页查询（MP风格）
     */
    @GetMapping("/selectPage")
    public Result selectPage(Notice notice,  // 作为查询条件
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<Notice> page = noticeService.page(notice, pageNum, pageSize);  // 自定义page方法

        return Result.success(page);
    }

}
