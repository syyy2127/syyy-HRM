package com.example.demo.dept.domain;

import lombok.Data;

/**
 * JWT 登录请求体
 * 封装登录时提交的用户名和密码
 */
@Data
public class JwtRequest {
    private String username;//用户名
    private String password;//密码
}