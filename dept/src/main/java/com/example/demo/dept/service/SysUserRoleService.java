package com.example.demo.dept.service;

import com.example.demo.dept.domain.SysUserRole;

import java.util.List;

/**
 * 用户-角色关联业务服务接口
 * 定义用户角色分配、查询及移除方法
 */
public interface SysUserRoleService {

    /**
     * 根据用户 ID 查询其所有角色关联
     * @param userId 用户 ID
     * @return 关联列表
     */
    List<SysUserRole> getUserRolesByUserId(Integer userId);

    /**
     * 为用户分配角色（覆盖原有角色，先删后增）
     * @param userId 用户 ID
     * @param roleIds 角色 ID 列表（空列表表示清除所有角色）
     * @return true 成功，false 失败
     */
    boolean assignRolesToUser(Integer userId, List<Integer> roleIds);

    /**
     * 移除用户的所有角色关联
     * @param userId 用户 ID
     * @return true 成功，false 失败
     */
    boolean removeRolesFromUser(Integer userId);
}
