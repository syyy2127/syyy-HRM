package com.example.demo.dept.controller;

import com.example.demo.dept.domain.SysRolePermission;
import com.example.demo.dept.service.SysRolePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色-权限关联管理控制器
 * 提供关联关系的 CRUD、按角色/权限查询及批量新增接口
 */
@RestController
@RequestMapping("/role-permissions")
public class SysRolePermissionController {

    @Autowired
    private SysRolePermissionService sysRolePermissionService;

    /**
     * 条件查询角色权限关联列表
     * @param sysRolePermission
     * @return 关联列表
     */
    @GetMapping("/list")
    public List<SysRolePermission> list(SysRolePermission sysRolePermission) {
        return sysRolePermissionService.getAllRolePermissions(sysRolePermission);
    }

    /**
     * 根据 ID 查询关联记录
     * @param id 关联 ID
     * @return 关联记录
     */
    @GetMapping("/{id}")
    public SysRolePermission getById(@PathVariable Integer id) {
        return sysRolePermissionService.getRolePermissionById(id);
    }

    /**
     * 新增关联
     * @param sysRolePermission 关联对象
     * @return true 成功，false 失败
     */
    @PostMapping
    public boolean add(@RequestBody SysRolePermission sysRolePermission) {
        return sysRolePermissionService.addRolePermission(sysRolePermission);
    }

    /**
     * 修改关联
     * @param sysRolePermission 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @PutMapping
    public boolean update(@RequestBody SysRolePermission sysRolePermission) {
        return sysRolePermissionService.updateRolePermission(sysRolePermission);
    }

    /**
     * 根据 ID 删除关联
     * @param id 关联 ID
     * @return true 成功，false 失败
     */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return sysRolePermissionService.deleteRolePermission(id);
    }

    /**
     * 根据角色 ID 查询其所有权限关联
     * @param roleId 角色 ID
     * @return 关联列表
     */
    @GetMapping("/by-role/{roleId}")
    public List<SysRolePermission> getByRoleId(@PathVariable Integer roleId) {
        return sysRolePermissionService.getRolePermissionsByRoleId(roleId);
    }

    /**
     * 根据权限 ID 查询所有拥有该权限的角色关联
     * @param permissionId 权限 ID
     * @return 关联列表
     */
    @GetMapping("/by-permission/{permissionId}")
    public List<SysRolePermission> getByPermissionId(@PathVariable Integer permissionId) {
        return sysRolePermissionService.getRolePermissionsByPermissionId(permissionId);
    }

    /**
     * 批量新增角色-权限关联
     * @param rolePermissions 关联对象列表（JSON 数组）
     * @return true 全部成功，false 至少一个失败
     */
    @PostMapping("/batch")
    public boolean batchAdd(@RequestBody List<SysRolePermission> rolePermissions) {
        return sysRolePermissionService.batchAddRolePermissions(rolePermissions);
    }
}
