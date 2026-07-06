package com.example.demo.dept.domain;

import lombok.Data;

import java.util.Date;

/**
 * 角色实体类
 * 对应数据库角色表
 */
@Data
public class SysRole {
    private Integer id;//角色 ID
    private String roleName;//角色名称
    private String status;//状态
    private String deleted;//逻辑删除标记
    private Date createTime;//创建时间
    private Date updateTime;//更新时间
    private Integer createBy;//创建人 ID
    private Integer updateBy;//更新人 ID
}
