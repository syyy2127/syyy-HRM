package com.example.demo.dept.service;

import com.example.demo.dept.domain.SysPermission;

import java.util.List;

/**
 * 权限业务服务接口
 * 定义权限相关的业务方法
 */
public interface SysPermissionService {

    /**
     * 条件查询权限列表
     * @param sysPermission
     * @return 权限列表
     */
    List<SysPermission> getAllPermissions(SysPermission sysPermission);

    /**
     * 根据 ID 查询权限
     * @param id 权限 ID
     * @return 权限信息
     */
    SysPermission getPermissionById(Integer id);

    /**
     * 根据角色 ID 查询该角色拥有的权限列表
     * @param roleId 角色 ID
     * @return 权限列表
     */
    List<SysPermission> getPermissionsByRoleId(Integer roleId);

    /**
     * 新增权限
     * @param sysPermission 权限对象
     * @return true 成功，false 失败
     */
    boolean addPermission(SysPermission sysPermission);

    /**
     * 修改权限
     * @param sysPermission 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    boolean updatePermission(SysPermission sysPermission);

    /**
     * 根据 ID 删除权限
     * @param id 权限 ID
     * @return true 成功，false 失败
     */
    boolean deletePermission(Integer id);

    /**
     * 校验用户是否拥有指定权限标识
     * @param userId 用户 ID
     * @param permission 权限标识
     * @return true 拥有，false 没有
     */
    boolean hasPermission(Integer userId, String permission);
}
