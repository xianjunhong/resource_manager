package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 所有资产表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AllAsset implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Integer id;
    /**
     * 资产图片
     */
    private String image;
    /**
     * 资产名称
     */
    private String name;
    /**
     * 资产数量
     */
    private Integer num;
    /**
     * 资产价格
     */
    private String price;
}