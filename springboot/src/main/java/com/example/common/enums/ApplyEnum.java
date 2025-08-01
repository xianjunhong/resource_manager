package com.example.common.enums;

public enum ApplyEnum {

    HEADER_PENDING("待主管审核"),
    HEADER_REJECTED("主管审核拒绝"),
    ADMIN_PENDING("主管审核通过，待管理员审核"),
    ADMIN_APPROVED("管理员审核通过"),
    ADMIN_REJECTED("管理员审核拒绝")
    ;



    public String status;
    ApplyEnum(String status) {
        this.status = status;
    }
}
