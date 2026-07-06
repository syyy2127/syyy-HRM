package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.SysPermission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 权限 Mapper 接口
 * 提供权限数据的增删改查及按角色查询操作
 */
@Mapper
public interface SysPermissionMapper {

    /**
     * 条件查询权限列表
     * @param sysPermission
     * @return 权限列表
     */
    List<SysPermission> selectAll(SysPermission sysPermission);

    /**
     * 根据 ID 查询权限
     * @param id 权限 ID
     * @return 权限信息
     */
    SysPermission selectById(Integer id);

    /**
     * 根据角色 ID 查询该角色拥有的权限列表
     * @param roleId 角色 ID
     * @return 权限列表
     */
    List<SysPermission> selectByRoleId(Integer roleId);

    /**
     * 新增权限
     * @param sysPermission 权限对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(SysPermission sysPermission);

    /**
     * 修改权限
     * @param sysPermission 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    int update(SysPermission sysPermission);

    /**
     * 根据 ID 删除权限
     * @param id 权限 ID
     * @return 影响行数（1 成功，0 失败）
     */
    int deleteById(Integer id);
}
