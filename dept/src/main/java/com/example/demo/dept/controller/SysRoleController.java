package com.example.demo.dept.controller;

import com.example.demo.dept.domain.SysRole;
import com.example.demo.dept.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色管理控制器
 * 提供角色的 CRUD 接口
 */
@RestController
@RequestMapping("/roles")
public class SysRoleController {

    @Autowired
    private SysRoleService sysRoleService;

    /**
     * 条件查询角色列表
     * @param sysRole
     * @return 角色列表
     */
    @GetMapping("/list")
    public List<SysRole> list(SysRole sysRole) {
        return sysRoleService.getAllRoles(sysRole);
    }

    /**
     * 根据 ID 查询角色
     * @param id 角色 ID
     * @return 角色信息
     */
    @GetMapping("/{id}")
    public SysRole getById(@PathVariable Integer id) {
        return sysRoleService.getRoleById(id);
    }

    /**
     * 新增角色
     * @param sysRole 角色对象（JSON）
     * @return true 成功，false 失败
     */
    @PostMapping
    public boolean add(@RequestBody SysRole sysRole) {
        return sysRoleService.addRole(sysRole);
    }

    /**
     * 修改角色
     * @param sysRole 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @PutMapping
    public boolean update(@RequestBody SysRole sysRole) {
        return sysRoleService.updateRole(sysRole);
    }

    /**
     * 根据 ID 删除角色
     * @param id 角色 ID
     * @return true 成功，false 失败
     */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return sysRoleService.deleteRole(id);
    }
}
