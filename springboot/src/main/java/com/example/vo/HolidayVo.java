package com.example.vo;

import lombok.Data;  // 保持 @Data 以确保 getter/setter

import java.time.LocalDate;

/**
 * <p>
 * 请假审批 VO
 * </p>
 *
 * @author Frank
 * @since 2025-08-01
 */
@Data
public class HolidayVo {

    private Integer id;

    private String reason;
    private String employeeName;

    private String departmentName;

    private LocalDate startDate;

    private LocalDate endDate;

    private String status;

    private String note;
}
