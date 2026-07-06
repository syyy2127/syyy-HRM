package com.example.demo.dept.domain;

import lombok.Data;

import java.util.Date;

/**
 * 权限实体类
 * 对应数据库权限表
 */
@Data
public class SysPermission {
    private Integer id;//权限 ID
    private String permissionName;//权限名称
    private String perms;//权限标识符
    private String url;//权限对应的 URL
    private String status;//状态
    private Integer pid;//父权限 ID
    private String deleted;//逻辑删除标记
    private Date createTime;//创建时间
    private Date updateTime;//更新时间
    private Integer createBy;//创建人 ID
    private Integer updateBy;//更新人 ID
}
