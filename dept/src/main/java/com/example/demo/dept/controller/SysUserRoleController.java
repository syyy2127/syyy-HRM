package com.example.demo.dept.controller;

import com.example.demo.dept.domain.SysUserRole;
import com.example.demo.dept.service.SysUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户-角色关联管理控制器
 * 提供按用户查询关联、分配角色及移除角色接口
 */
@RestController
@RequestMapping("/user-roles")
public class SysUserRoleController {

    @Autowired
    private SysUserRoleService sysUserRoleService;

    /**
     * 根据用户 ID 查询其所有角色关联
     * @param userId 用户 ID
     * @return 关联列表
     */
    @GetMapping("/user/{userId}")
    public List<SysUserRole> getByUserId(@PathVariable Integer userId) {
        return sysUserRoleService.getUserRolesByUserId(userId);
    }

    /**
     * 为用户分配角色（覆盖原有角色）
     * @param userId 用户 ID
     * @param roleIds 角色 ID 列表
     * @return true 成功，false 失败
     */
    @PostMapping("/assign")
    public boolean assignRoles(@RequestParam Integer userId, @RequestBody List<Integer> roleIds) {
        return sysUserRoleService.assignRolesToUser(userId, roleIds);
    }

    /**
     * 移除用户的所有角色关联
     * @param userId 用户 ID
     * @return true 成功，false 失败
     */
    @DeleteMapping("/user/{userId}")
    public boolean removeRoles(@PathVariable Integer userId) {
        return sysUserRoleService.removeRolesFromUser(userId);
    }
}
