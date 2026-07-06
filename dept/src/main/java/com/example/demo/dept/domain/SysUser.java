package com.example.demo.dept.domain;

import lombok.Data;

import java.util.Date;

/**
 * 用户实体类
 * 对应数据库用户表
 */
@Data
public class SysUser {
    private Integer id;//用户 ID
    private Integer roleId;//角色 ID
    private String username;//用户名
    private String password;//密码
    private String salet;//盐值
    private Date createTime;//创建时间
    private Date updateTime;//更新时间
    private Integer createBy;//创建人 ID
    private Integer updateBy;//更新人 ID
    private String status;//状态
    private String deleted;//逻辑删除标记
    private String remark;//备注

    // ========== 非表字段，用于前端展示或关联查询 ==========
    private SysRole role;//关联的角色对象
}
