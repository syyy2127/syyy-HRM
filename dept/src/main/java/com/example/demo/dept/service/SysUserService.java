package com.example.demo.dept.service;

import com.example.demo.dept.domain.SysUser;

import java.util.List;

/**
 * 用户业务服务接口
 * 定义用户相关的业务方法
 */
public interface SysUserService {

    /**
     * 条件查询用户列表
     * @param sysUser
     * @return 用户列表
     */
    List<SysUser> getAllUsers(SysUser sysUser);

    /**
     * 根据 ID 查询用户
     * @param id 用户 ID
     * @return 用户信息
     */
    SysUser getUserById(Integer id);

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息，不存在返回 null
     */
    SysUser getUserByUsername(String username);

    /**
     * 新增用户
     * @param sysUser 用户对象
     * @return true 成功，false 失败
     */
    boolean addUser(SysUser sysUser);

    /**
     * 修改用户
     * @param sysUser 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    boolean updateUser(SysUser sysUser);

    /**
     * 根据 ID 删除用户
     * @param id 用户 ID
     * @return true 成功，false 失败
     */
    boolean deleteUser(Integer id);
}
