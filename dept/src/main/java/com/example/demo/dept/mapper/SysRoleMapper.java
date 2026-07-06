package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.SysRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 角色 Mapper 接口
 * 提供角色数据的增删改查操作
 */
@Mapper
public interface SysRoleMapper {

    /**
     * 条件查询角色列表
     * @param sysRole
     * @return 角色列表
     */
    List<SysRole> selectAll(SysRole sysRole);

    /**
     * 根据 ID 查询角色
     * @param id 角色 ID
     * @return 角色信息
     */
    SysRole selectById(Integer id);

    /**
     * 新增角色
     * @param sysRole 角色对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(SysRole sysRole);

    /**
     * 修改角色
     * @param sysRole 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    int update(SysRole sysRole);

    /**
     * 根据 ID 删除角色
     * @param id 角色 ID
     * @return 影响行数（1 成功，0 失败）
     */
    int deleteById(Integer id);
}
