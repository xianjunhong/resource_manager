package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Notice;

import java.util.List;

/**
 * 公告Service接口
 */
public interface NoticeService extends IService<Notice> {  // 继承MP的IService，提供标准CRUD

    /**
     * 查询所有（支持条件）
     *
     * @param notice 查询条件
     * @return 列表
     */
    List<Notice> list(Notice notice);

    /**
     * 分页查询（支持条件）
     *
     * @param notice   查询条件
     * @param pageNum  当前页
     * @param pageSize 每页大小
     * @return IPage
     */
    IPage<Notice> page(Notice notice, Integer pageNum, Integer pageSize);

}
