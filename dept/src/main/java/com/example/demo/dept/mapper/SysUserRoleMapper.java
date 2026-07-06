package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.SysUserRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户-角色关联 Mapper 接口
 * 提供用户角色关联的按用户查询、新增及按用户/角色删除操作
 */
@Mapper
public interface SysUserRoleMapper {

    /**
     * 根据用户 ID 查询其所有角色关联
     * @param userId 用户 ID
     * @return 关联列表
     */
    List<SysUserRole> selectByUserId(Integer userId);

    /**
     * 新增用户角色关联
     * @param sysUserRole 关联对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(SysUserRole sysUserRole);

    /**
     * 根据用户 ID 删除其所有角色关联（移除用户的所有角色）
     * @param userId 用户 ID
     * @return 影响行数
     */
    int deleteByUserId(Integer userId);

    /**
     * 根据角色 ID 删除该角色下的所有用户关联（移除角色的所有用户）
     * @param roleId 角色 ID
     * @return 影响行数
     */
    int deleteByRoleId(Integer roleId);
}
