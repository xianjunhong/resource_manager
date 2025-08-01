package com.example.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 资产信息
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Getter
@Setter
@TableName("asset_allocation")
public class AssetAllocation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 员工ID
     */
    @TableField("employee_id")
    private Integer employeeId;


    /**
     * 资产ID
     */
    @TableField("asset_id")
    private Integer assetId;

    /**
     * 申请时间 (改DATETIME)
     */
    @TableField("time")
    private LocalDateTime time;

    /**
     * 审批状态
     */
    @TableField("status")
    private String status;

    /**
     * 审批备注
     */
    @TableField("note")
    private String note;

    /**
     * 申请数量
     */
    @TableField("num")
    private Integer num;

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
