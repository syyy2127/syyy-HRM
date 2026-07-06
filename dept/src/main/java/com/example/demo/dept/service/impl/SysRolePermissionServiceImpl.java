package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysRolePermission;
import com.example.demo.dept.mapper.SysRolePermissionMapper;
import com.example.demo.dept.service.SysRolePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 角色-权限关联业务服务实现类
 */
@Service
public class SysRolePermissionServiceImpl implements SysRolePermissionService {

    @Autowired
    private SysRolePermissionMapper sysRolePermissionMapper;

    /**
     * 条件查询角色权限关联列表
     * @param sysRolePermission
     * @return 关联列表
     */
    @Override
    public List<SysRolePermission> getAllRolePermissions(SysRolePermission sysRolePermission) {
        return sysRolePermissionMapper.selectAll(sysRolePermission);
    }

    /**
     * 根据 ID 查询关联记录
     * @param id 关联 ID
     * @return 关联记录
     */
    @Override
    public SysRolePermission getRolePermissionById(Integer id) {
        return sysRolePermissionMapper.selectById(id);
    }

    /**
     * 新增关联
     * @param sysRolePermission 关联对象
     * @return true 成功，false 失败
     */
    @Override
    public boolean addRolePermission(SysRolePermission sysRolePermission) {
        return sysRolePermissionMapper.insert(sysRolePermission) > 0;
    }

    /**
     * 修改关联
     * @param sysRolePermission 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @Override
    public boolean updateRolePermission(SysRolePermission sysRolePermission) {
        return sysRolePermissionMapper.update(sysRolePermission) > 0;
    }

    /**
     * 根据 ID 删除关联
     * @param id 关联 ID
     * @return true 成功，false 失败
     */
    @Override
    public boolean deleteRolePermission(Integer id) {
        return sysRolePermissionMapper.deleteById(id) > 0;
    }

    /**
     * 根据角色 ID 查询其所有权限关联
     * @param roleId 角色 ID
     * @return 关联列表
     */
    @Override
    public List<SysRolePermission> getRolePermissionsByRoleId(Integer roleId) {
        return sysRolePermissionMapper.selectByRoleId(roleId);
    }

    /**
     * 根据权限 ID 查询所有拥有该权限的角色关联
     * @param permissionId 权限 ID
     * @return 关联列表
     */
    @Override
    public List<SysRolePermission> getRolePermissionsByPermissionId(Integer permissionId) {
        return sysRolePermissionMapper.selectByPermissionId(permissionId);
    }

    /**
     * 批量新增角色-权限关联
     * @param rolePermissions 关联对象列表
     * @return true 全部成功，false 至少一个失败
     */
    @Override
    public boolean batchAddRolePermissions(List<SysRolePermission> rolePermissions) {
        return sysRolePermissionMapper.batchInsert(rolePermissions) == rolePermissions.size();
    }
}