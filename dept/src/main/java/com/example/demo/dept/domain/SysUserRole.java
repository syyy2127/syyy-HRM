package com.example.demo.dept.domain;

import lombok.Data;

/**
 * 用户-角色关联实体类
 * 对应数据库用户角色关联表
 */
@Data
public class SysUserRole {
    private Integer id;//ID
    private Integer userId;//用户 ID
    private Integer roleId;//角色 ID
}
