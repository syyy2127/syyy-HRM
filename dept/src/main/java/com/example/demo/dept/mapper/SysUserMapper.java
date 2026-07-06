package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户 Mapper 接口
 * 提供用户数据的增删改查及按用户名查询操作
 */
@Mapper
public interface SysUserMapper {

    /**
     * 条件查询用户列表
     * @param sysUser
     * @return 用户列表
     */
    List<SysUser> selectAll(SysUser sysUser);

    /**
     * 根据 ID 查询用户
     * @param id 用户 ID
     * @return 用户信息
     */
    SysUser selectById(Integer id);

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息，不存在返回 null
     */
    SysUser selectByUsername(String username);

    /**
     * 新增用户
     * @param sysUser 用户对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(SysUser sysUser);

    /**
     * 修改用户
     * @param sysUser 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    int update(SysUser sysUser);

    /**
     * 根据 ID 删除用户
     * @param id 用户 ID
     * @return 影响行数（1 成功，0 失败）
     */
    int deleteById(Integer id);
}
