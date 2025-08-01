package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Holiday;  // 假设你的 Entity 是 Holiday
import com.example.vo.HolidayVo;
import org.apache.ibatis.annotations.Param;

// 假设 HolidayMapper 继承 BaseMapper<Holiday>（MP 风格）
public interface HolidayMapper extends BaseMapper<Holiday> {

    /**
     * 查询请假 VO（departmentId、employeeId 和 status 可选；分页）
     * @param page 分页对象
     * @param departmentId 部门 ID（可选，null 时忽略）
     * @param employeeId 员工 ID（可选，null 时忽略）
     * @param status 状态（可选，null 时忽略）
     * @return Page<HolidayVo>
     */
    Page<HolidayVo> selectHolidayVo(Page<HolidayVo> page,
                                    @Param("departmentId") Integer departmentId,
                                    @Param("employeeId") Integer employeeId,
                                    @Param("status") String status);
}
