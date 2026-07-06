package com.example.demo.dept.domain;

import lombok.Data;

/**
 * JWT 登录响应体
 * 封装登录成功后返回的 Token
 */
@Data
public class JwtResponse {
    private String token;

    public JwtResponse(String token) {
        this.token = token;
    }
}
