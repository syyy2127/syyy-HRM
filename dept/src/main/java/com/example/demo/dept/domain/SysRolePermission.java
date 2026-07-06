package com.example.demo.dept.domain;

import lombok.Data;
import java.util.Date;

/**
 * 角色-权限关联实体类
 * 对应数据库角色权限关联表
 */
@Data
public class SysRolePermission {
    private Integer id;//ID
    private Integer roleId;//角色 ID
    private Integer permissionId;//权限 ID
    private Date createTime;//创建时间
    private Date updateTime;//更新时间
    private Integer createBy;//创建人 ID
    private Integer updateBy;//更新人 ID

    // ========== 非表字段，用于前端展示 ==========
    private String roleName;//角色名称
    private String permissionName;//权限名称
}
