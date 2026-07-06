package com.example.demo.dept.service;

import com.example.demo.dept.domain.SysRole;

import java.util.List;

/**
 * 角色业务服务接口
 * 定义角色相关的业务方法
 */
public interface SysRoleService {

    /**
     * 条件查询角色列表
     * @param sysRole 包含查询条件
     * @return 角色列表
     */
    List<SysRole> getAllRoles(SysRole sysRole);

    /**
     * 根据 ID 查询角色
     * @param id 角色 ID
     * @return 角色信息
     */
    SysRole getRoleById(Integer id);

    /**
     * 新增角色
     * @param sysRole 角色对象
     * @return true 成功，false 失败
     */
    boolean addRole(SysRole sysRole);

    /**
     * 修改角色
     * @param sysRole 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    boolean updateRole(SysRole sysRole);

    /**
     * 根据 ID 删除角色
     * @param id 角色 ID
     * @return true 成功，false 失败
     */
    boolean deleteRole(Integer id);
}
