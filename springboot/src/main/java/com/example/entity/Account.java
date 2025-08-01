package com.example.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @TableField(exist = false)
    private Integer id;

    @TableField(exist = false)
    private String username;

    @TableField(exist = false)
    private String name;

    @TableField(exist = false)
    private String password;

    @TableField(exist = false)
    private String role;

    @TableField(exist = false)
    private String newPassword;

    @TableField(exist = false)
    private String avatar;

    @TableField(exist = false)
    private String token;
}