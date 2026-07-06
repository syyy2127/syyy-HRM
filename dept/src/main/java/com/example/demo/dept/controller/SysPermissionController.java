package com.example.demo.dept.controller;

import com.example.demo.dept.domain.SysPermission;
import com.example.demo.dept.domain.SysUser;
import com.example.demo.dept.domain.SysUserRole;
import com.example.demo.dept.service.SysPermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 权限管理控制器
 * 提供权限的 CRUD 及按角色查询接口
 */
@RestController
@RequestMapping("/permissions")
public class SysPermissionController {

    @Autowired
    private SysPermissionService sysPermissionService;

    /**
     * 条件查询权限列表
     * @param sysPermission
     * @return 权限列表
     */
    @GetMapping("/list")
    public List<SysPermission> list(SysPermission sysPermission) {
        return sysPermissionService.getAllPermissions(sysPermission);
    }

    /**
     * 根据 ID 查询权限
     * @param id 权限 ID
     * @return 权限信息
     */
    @GetMapping("/{id}")
    public SysPermission getById(@PathVariable Integer id) {
        return sysPermissionService.getPermissionById(id);
    }

    /**
     * 根据角色 ID 查询权限列表
     * @param roleId 角色 ID
     * @return 该角色拥有的权限列表
     */
    @GetMapping("/role/{roleId}")
    public List<SysPermission> getByRoleId(@PathVariable Integer roleId) {
        return sysPermissionService.getPermissionsByRoleId(roleId);
    }

    /**
     * 新增权限
     * @param sysPermission 权限对象（JSON）
     * @return true 成功，false 失败
     */
    @PostMapping
    public boolean add(@RequestBody SysPermission sysPermission) {
        return sysPermissionService.addPermission(sysPermission);
    }

    /**
     * 修改权限
     * @param sysPermission 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @PutMapping
    public boolean update(@RequestBody SysPermission sysPermission) {
        return sysPermissionService.updatePermission(sysPermission);
    }

    /**
     * 根据 ID 删除权限
     * @param id 权限 ID
     * @return true 成功，false 失败
     */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return sysPermissionService.deletePermission(id);
    }
}
