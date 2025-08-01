package com.example.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 所有资产
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Getter
@Setter
@TableName("asset_catalog")
public class AssetCatalog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 资产图片
     */
    @TableField("image")
    private String image;

    /**
     * 资产名称
     */
    @TableField("name")
    private String name;

    /**
     * 资产数量 (库存)
     */
    @TableField("num")
    private Integer num;

    /**
     * 资产价格 (用DECIMAL精确)
     */
    @TableField("price")
    private BigDecimal price;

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
