package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.SysRolePermission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 角色-权限关联 Mapper 接口
 * 提供关联数据的增删改查及按角色/权限查询、批量新增操作
 */
@Mapper
public interface SysRolePermissionMapper {

    /**
     * 条件查询角色权限关联列表
     * @param sysRolePermission
     * @return 关联列表
     */
    List<SysRolePermission> selectAll(SysRolePermission sysRolePermission);

    /**
     * 根据 ID 查询关联记录
     * @param id 关联 ID
     * @return 关联记录
     */
    SysRolePermission selectById(Integer id);

    /**
     * 新增关联
     * @param sysRolePermission 关联对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(SysRolePermission sysRolePermission);

    /**
     * 修改关联
     * @param sysRolePermission 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    int update(SysRolePermission sysRolePermission);

    /**
     * 根据 ID 删除关联
     * @param id 关联 ID
     * @return 影响行数（1 成功，0 失败）
     */
    int deleteById(Integer id);

    /**
     * 根据角色 ID 查询其所有权限关联
     * @param roleId 角色 ID
     * @return 关联列表
     */
    List<SysRolePermission> selectByRoleId(Integer roleId);

    /**
     * 根据权限 ID 查询所有拥有该权限的角色关联
     * @param permissionId 权限 ID
     * @return 关联列表
     */
    List<SysRolePermission> selectByPermissionId(Integer permissionId);

    /**
     * 批量新增角色-权限关联
     * @param rolePermissions 关联对象列表
     * @return 影响行数
     */
    int batchInsert(List<SysRolePermission> rolePermissions);
}