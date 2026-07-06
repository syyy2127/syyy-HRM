package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysPermission;
import com.example.demo.dept.domain.SysUserRole;
import com.example.demo.dept.mapper.SysPermissionMapper;
import com.example.demo.dept.mapper.SysUserRoleMapper;
import com.example.demo.dept.service.SysPermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 权限业务服务实现类
 */
@Service
public class SysPermissionServiceImpl implements SysPermissionService {

    @Autowired
    private SysPermissionMapper sysPermissionMapper;

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    /**
     * 条件查询权限列表
     * @param sysPermission
     * @return 权限列表
     */
    @Override
    public List<SysPermission> getAllPermissions(SysPermission sysPermission) {
        return sysPermissionMapper.selectAll(sysPermission);
    }

    /**
     * 根据 ID 查询权限
     * @param id 权限 ID
     * @return 权限信息
     */
    @Override
    public SysPermission getPermissionById(Integer id) {
        return sysPermissionMapper.selectById(id);
    }

    /**
     * 根据角色 ID 查询该角色拥有的权限列表
     * @param roleId 角色 ID
     * @return 权限列表
     */
    @Override
    public List<SysPermission> getPermissionsByRoleId(Integer roleId) {
        return sysPermissionMapper.selectByRoleId(roleId);
    }

    /**
     * 新增权限
     * @param sysPermission 权限对象
     * @return true 成功，false 失败
     */
    @Override
    public boolean addPermission(SysPermission sysPermission) {
        return sysPermissionMapper.insert(sysPermission) > 0;
    }

    /**
     * 修改权限
     * @param sysPermission 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @Override
    public boolean updatePermission(SysPermission sysPermission) {
        return sysPermissionMapper.update(sysPermission) > 0;
    }

    /**
     * 根据 ID 删除权限
     * @param id 权限 ID
     * @return true 成功，false 失败
     */
    @Override
    public boolean deletePermission(Integer id) {
        return sysPermissionMapper.deleteById(id) > 0;
    }

    /**
     * 校验用户是否拥有指定权限标识
     * 通过用户 ID 查询其所有角色，再查询每个角色拥有的权限列表，
     * 判断指定权限标识是否在其中。
     *
     * @param userId 用户 ID
     * @param permission 权限标识（如 user:add）
     * @return true 拥有，false 没有
     */
    @Override
    public boolean hasPermission(Integer userId, String permission) {
        // 获取用户所有角色
        List<SysUserRole> userRoles = sysUserRoleMapper.selectByUserId(userId);
        if (userRoles.isEmpty()) {
            return false;
        }

        // 遍历角色，获取角色所有权限并匹配
        for (SysUserRole userRole : userRoles) {
            List<SysPermission> permissions = sysPermissionMapper.selectByRoleId(userRole.getRoleId());
            for (SysPermission perm : permissions) {
                if (perm.getPerms().equals(permission)) {
                    return true;
                }
            }
        }

        return false;
    }
}
