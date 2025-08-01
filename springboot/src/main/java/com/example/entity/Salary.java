package com.example.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 薪资信息表
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Getter
@Setter
@TableName("salary")
public class Salary implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 员工ID
     */
    @TableField("employee_id")
    private Integer employeeId;

    /**
     * 基础薪资
     */
    @TableField("base_salary")
    private BigDecimal baseSalary;

    /**
     * 奖金
     */
    @TableField("bonus")
    private BigDecimal bonus;

    /**
     * 扣除金额
     */
    @TableField("deduction")
    private BigDecimal deduction;

    /**
     * 净工资
     */
    @TableField("net_salary")
    private BigDecimal netSalary;

    /**
     * 支付时间
     */
    @TableField("pay_date")
    private LocalDate payDate;

    /**
     * 开始时间
     */
    @TableField("start_date")
    private LocalDate startDate;

    /**
     * 结束时间
     */
    @TableField("end_date")
    private LocalDate endDate;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    @TableField(exist = false)
    private String employeeName;
    @TableField(exist = false)
    private String departmentName;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)  // 正确：只读（输出），忽略写（不解析）
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)  // 正确：只读（输出），忽略写（不解析）
    private LocalDateTime updateTime;
}
