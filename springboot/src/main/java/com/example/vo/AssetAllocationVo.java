package com.example.vo;
import lombok.Data;  // 导入 Lombok

@Data  // 这行会生成所有 getter/sette
public class AssetAllocationVo {

    private Integer id;
    private String image;
    private String employeeName;
    private String departmentName;
    private String assetName;
    private Integer applyNum;
    private String applyStatus;


    private String note;
}
