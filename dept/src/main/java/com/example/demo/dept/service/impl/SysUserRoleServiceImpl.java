package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysUserRole;
import com.example.demo.dept.mapper.SysUserRoleMapper;
import com.example.demo.dept.service.SysRoleService;
import com.example.demo.dept.service.SysUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户-角色关联业务服务实现类
 */
@Service
public class SysUserRoleServiceImpl implements SysUserRoleService {

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    /**
     * 根据用户 ID 查询其所有角色关联
     * @param userId 用户 ID
     * @return 关联列表
     */
    @Override
    public List<SysUserRole> getUserRolesByUserId(Integer userId) {
        return sysUserRoleMapper.selectByUserId(userId);
    }

    /**
     * 为用户分配角色
     * 先删除用户原有所有角色关联，再批量新增新的角色关联
     * @param userId 用户 ID
     * @param roleIds 角色 ID 列表（空列表表示清除所有角色）
     * @return true 成功，false 失败
     */
    @Override
    @Transactional  // 事务保证原子性（先删后增）
    public boolean assignRolesToUser(Integer userId, List<Integer> roleIds) {
        // 先删除用户原有角色
        sysUserRoleMapper.deleteByUserId(userId);

        // 添加新角色
        for (Integer roleId : roleIds) {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(userId);
            userRole.setRoleId(roleId);
            sysUserRoleMapper.insert(userRole);
        }
        return true;
    }

    /**
     * 移除用户的所有角色关联
     * @param userId 用户 ID
     * @return true 成功，false 失败
     */
    @Override
    @Transactional
    public boolean removeRolesFromUser(Integer userId) {
        return sysUserRoleMapper.deleteByUserId(userId) > 0;
    }
}