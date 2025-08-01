package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.Notice;
import com.example.mapper.NoticeMapper;  // 假设你的Mapper
import com.example.service.NoticeService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;  // 用于判空

import java.util.List;

/**
 * 公告Service实现
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {

    @Override
    public List<Notice> list(Notice notice) {
        LambdaQueryWrapper<Notice> wrapper = new LambdaQueryWrapper<>();
        // 示例条件：根据Notice对象的字段动态添加（可扩展）
        if (StringUtils.hasText(notice.getTitle())) {  // 假设Notice有title字段
            wrapper.like(Notice::getTitle, notice.getTitle());
        }
        // 添加更多条件，如 if (notice.getId() != null) wrapper.eq(Notice::getId, notice.getId());

        return baseMapper.selectList(wrapper);  // 或 this.list(wrapper);
    }

    @Override
    public IPage<Notice> page(Notice notice, Integer pageNum, Integer pageSize) {
        Page<Notice> page = new Page<>(pageNum, pageSize);  // 创建MP Page对象

        LambdaQueryWrapper<Notice> wrapper = new LambdaQueryWrapper<>();
        // 示例条件：同上
        if (StringUtils.hasText(notice.getTitle())) {
            wrapper.like(Notice::getTitle, notice.getTitle());
        }
        // 添加排序：wrapper.orderByDesc(Notice::getCreateTime);  // 假设有createTime字段

        return baseMapper.selectPage(page, wrapper);  // 或 this.page(page, wrapper);
    }

}
