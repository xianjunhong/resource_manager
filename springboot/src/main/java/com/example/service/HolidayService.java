package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Holiday;
import com.example.vo.HolidayVo;

/**
 * <p>
 * 请假审批表 服务类
 * </p>
 *
 * @author Frank
 * @since 2025-08-01
 */
public interface HolidayService extends IService<Holiday> {

    void add(Holiday holiday);

    Page<HolidayVo> selectPageWithRecord(Holiday holiday, Integer pageNum, Integer pageSize);

    Page<HolidayVo> selectPageWithApply(Holiday holiday, Integer pageNum, Integer pageSize);

    void approveApply(Holiday holiday);

    void rejectApply(Holiday holiday);
}
