package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysUser;
import com.example.demo.dept.mapper.SysUserMapper;
import com.example.demo.dept.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户业务服务实现类
 */
@Service
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 条件查询用户列表
     * @param sysUser
     * @return 用户列表
     */
    @Override
    public List<SysUser> getAllUsers(SysUser sysUser) {
        return sysUserMapper.selectAll(sysUser);
    }

    /**
     * 根据 ID 查询用户
     * @param id 用户 ID
     * @return 用户信息
     */
    @Override
    public SysUser getUserById(Integer id) {
        return sysUserMapper.selectById(id);
    }

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息，不存在返回 null
     */
    @Override
    public SysUser getUserByUsername(String username) {
        return sysUserMapper.selectByUsername(username);
    }

    /**
     * 新增用户
     * @param sysUser 用户对象
     * @return true 成功，false 失败
     */
    @Override
    public boolean addUser(SysUser sysUser) {
        return sysUserMapper.insert(sysUser) > 0;
    }

    /**
     * 修改用户
     * @param sysUser 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @Override
    public boolean updateUser(SysUser sysUser) {
        return sysUserMapper.update(sysUser) > 0;
    }

    /**
     * 根据 ID 删除用户
     * @param id 用户 ID
     * @return true 成功，false 失败
     */
    @Override
    public boolean deleteUser(Integer id) {
        return sysUserMapper.deleteById(id) > 0;
    }
}