package com.example.demo.dept.controller;

import com.example.demo.dept.domain.SysPermission;
import com.example.demo.dept.domain.SysUser;
import com.example.demo.dept.domain.SysUserRole;
import com.example.demo.dept.jwt.JwtTokenUtil;
import com.example.demo.dept.mapper.SysPermissionMapper;
import com.example.demo.dept.mapper.SysUserRoleMapper;
import com.example.demo.dept.service.SysPermissionService;
import com.example.demo.dept.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户管理控制器
 * 提供用户的 CRUD、按用户名查询及权限获取接口
 */
@RestController
@RequestMapping("/users")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysPermissionService sysPermissionService;

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Autowired
    private SysPermissionMapper sysPermissionMapper;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    /**
     * 条件查询用户列表
     * @param sysUser
     * @return 用户列表
     */
    @GetMapping("/list")
    public List<SysUser> list(SysUser sysUser) {
        return sysUserService.getAllUsers(sysUser);
    }

    /**
     * 根据 ID 查询用户
     * @param id 用户 ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public SysUser getById(@PathVariable Integer id) {
        return sysUserService.getUserById(id);
    }

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息
     */
    @GetMapping("/username/{username}")
    public SysUser getByUsername(@PathVariable String username) {
        return sysUserService.getUserByUsername(username);
    }

    /**
     * 新增用户
     * @param sysUser 用户对象（JSON）
     * @return true 成功，false 失败
     */
    @PostMapping
    public boolean add(@RequestBody SysUser sysUser) {
        return sysUserService.addUser(sysUser);
    }

    /**
     * 修改用户
     * @param sysUser 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @PutMapping
    public boolean update(@RequestBody SysUser sysUser) {
        return sysUserService.updateUser(sysUser);
    }

    /**
     * 根据 ID 删除用户
     * @param id 用户 ID
     * @return true 成功，false 失败
     */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return sysUserService.deleteUser(id);
    }

    /**
     * 获取当前用户的权限标识列表
     * @param token 请求头 Authorization 中的 JWT Token
     * @return 权限标识列表（如 ["user:add", "user:edit"]）
     *         管理员返回所有权限，普通用户返回其角色所拥有的权限
     */
    @GetMapping("/permissions")
    public List<String> getUserPermissions(@RequestHeader("Authorization") String token) {
        String username = jwtTokenUtil.extractUsername(token.substring(7));
        SysUser user = sysUserService.getUserByUsername(username);

        if ("admin".equals(user.getUsername())) {
            // 管理员返回所有权限
            return sysPermissionService.getAllPermissions(new SysPermission()).stream()
                    .map(SysPermission::getPerms)
                    .collect(Collectors.toList());
        }

        // 普通用户返回自己的权限
        List<String> permissions = new ArrayList<>();
        List<SysUserRole> userRoles = sysUserRoleMapper.selectByUserId(user.getId());
        for (SysUserRole userRole : userRoles) {
            List<SysPermission> perms = sysPermissionMapper.selectByRoleId(userRole.getRoleId());
            perms.forEach(p -> permissions.add(p.getPerms()));
        }

        return permissions;
    }
}
