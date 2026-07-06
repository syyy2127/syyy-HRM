package com.example.demo.dept.domain;

import lombok.Data;

/**
 * 部门实体类
 * 对应数据库部门表
 */
@Data
public class TDept {
    private Integer id;//部门 ID
    private String deptName;//部门名称
    private String deptLoc;//部门位置
}
