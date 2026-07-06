package com.example.demo.dept.domain;

import lombok.Data;

import java.util.Date;

/**
 * 员工实体类
 * 对应数据库员工表
 */
@Data
public class SysEmployee {
    private Integer id;//员工ID
    private String employeeName;//员工姓名
    private String sex;//性别
    private String birth;//出生日期
    private String idNo;//身份证号
    private String maritalStatus;//婚姻状况
    private String nation;//民族
    private String politicCounterance;//政治面貌
    private String email;//邮箱
    private String phone;//手机号
    private String address;//地址
    private Integer deptId;//所属部门 ID
    private String positionName;//职位名称
    private Integer academicTitle;//职称
    private String educationalBackground;//学历
    private String school;//毕业学校
    private Date entryTime;//入职时间
    private String status;//状态
    private TDept tDept;//关联的部门对象
}