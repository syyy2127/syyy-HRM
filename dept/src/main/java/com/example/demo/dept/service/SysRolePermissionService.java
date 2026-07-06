package com.example.demo.dept.service;

import com.example.demo.dept.domain.SysRolePermission;
import java.util.List;

/**
 * 角色-权限关联业务服务接口
 * 定义关联关系的增删改查及按角色/权限查询、批量新增方法
 */
public interface SysRolePermissionService {

    /**
     * 条件查询角色权限关联列表
     * @param sysRolePermission 包含查询条件
     * @return 关联列表
     */
    List<SysRolePermission> getAllRolePermissions(SysRolePermission sysRolePermission);

    /**
     * 根据 ID 查询关联记录
     * @param id 关联 ID
     * @return 关联记录
     */
    SysRolePermission getRolePermissionById(Integer id);

    /**
     * 新增关联
     * @param sysRolePermission 关联对象
     * @return true 成功，false 失败
     */
    boolean addRolePermission(SysRolePermission sysRolePermission);

    /**
     * 修改关联
     * @param sysRolePermission 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    boolean updateRolePermission(SysRolePermission sysRolePermission);

    /**
     * 根据 ID 删除关联
     * @param id 关联 ID
     * @return true 成功，false 失败
     */
    boolean deleteRolePermission(Integer id);

    /**
     * 根据角色 ID 查询其所有权限关联
     * @param roleId 角色 ID
     * @return 关联列表
     */
    List<SysRolePermission> getRolePermissionsByRoleId(Integer roleId);

    /**
     * 根据权限 ID 查询所有拥有该权限的角色关联
     * @param permissionId 权限 ID
     * @return 关联列表
     */
    List<SysRolePermission> getRolePermissionsByPermissionId(Integer permissionId);

    /**
     * 批量新增角色-权限关联
     * @param rolePermissions 关联对象列表
     * @return true 全部成功，false 至少一个失败
     */
    boolean batchAddRolePermissions(List<SysRolePermission> rolePermissions);
}