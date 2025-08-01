package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@TableName("employee")
public class Employee extends Account implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("username")
    private String username;

    @TableField("password")
    private String password;

    @TableField("name")
    private String name;

    @TableField("avatar")
    private String avatar;

    @TableField("role")
    private String role;

    @TableField("phone")
    private String phone;

    @TableField("email")
    private String email;

    @TableField("level")
    private String level;


    @TableField("department_id")
    private Integer departmentId;

    @TableField(exist = false)
    private Integer departmentName;

    @TableField("create_time")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)  // 正确：只读（输出），忽略写（不解析）
    private LocalDateTime createTime;

    @TableField("update_time")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)  // 正确：只读（输出），忽略写（不解析）
    private LocalDateTime updateTime;
}