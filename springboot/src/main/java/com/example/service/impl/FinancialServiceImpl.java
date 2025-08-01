package com.example.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Financial;
import com.example.entity.Notice;
import com.example.mapper.FinancialMapper;
import com.example.service.FinancialService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 财务支出表 服务实现类
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Service
public class FinancialServiceImpl extends ServiceImpl<FinancialMapper, Financial> implements FinancialService {

    @Resource
    private FinancialMapper financialMapper;
    @Override
    public List<Map<String, Object>> selectDepartmentStats() {
        return financialMapper.selectDepartmentStats();
    }

    @Override
    public IPage<Financial> selectPage(Financial financial, Integer pageNum, Integer pageSize) {
        Page<Financial> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Financial> wrapper = new LambdaQueryWrapper<>();
        // 示例条件：同上
        if (ObjectUtil.isNotEmpty(financial.getDepartmentId())) {
            wrapper.like(Financial::getDepartmentId, financial.getDepartmentId());
        }
        if (ObjectUtil.isNotEmpty(financial.getName())) {
            wrapper.like(Financial::getName, financial.getName());
        }
        // 添加排序：wrapper.orderByDesc(Notice::getCreateTime);  // 假设有createTime字段

        return baseMapper.selectPage(page, wrapper);  // 或 this.page(page, wrapper);
    }
}
