package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysUser;
import com.example.demo.dept.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * JWT 用户详情服务实现
 * 实现 Spring Security 的 UserDetailsService，用于加载用户认证信息
 */
@Service
public class JwtUserDetailsService implements UserDetailsService {

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 根据用户名加载用户详情
     * 供 Spring Security 认证和 JWT 过滤器调用
     *
     * @param username 用户名
     * @return UserDetails 用户详情对象（包含用户名、密码、权限）
     * @throws UsernameNotFoundException 用户不存在时抛出
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser sysUser = sysUserMapper.selectByUsername(username);
        if (sysUser == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
        // 权限列表暂时为空（待后续通过角色权限动态加载）
        return new User(sysUser.getUsername(), sysUser.getPassword(), new ArrayList<>());
    }
}
