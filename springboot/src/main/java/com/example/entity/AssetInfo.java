package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 资产申请表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssetInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Integer id;
    /**
     * 员工ID
     */
    private Integer employeeId;
    /**
     * 部门ID
     */
    private Integer departmentId;
    /**
     * 资产ID
     */
    private Integer assetId;
    /**
     * 资产名称
     */
    private String name;
    /**
     * 申请时间
     */
    private String time;
    /**
     * 审批状态
     */
    private String status;
    /**
     * 审批备注
     */
    private String note;
    /**
     * 申请数量
     */
    private Integer num;
    /**
     * 员工姓名（关联查询用）
     */
    private String employeeName;
    /**
     * 部门名称（关联查询用）
     */
    private String departmentName;
    /**
     * 资产名称（关联查询用，all_asset.name）
     */
    private String assetName;
}