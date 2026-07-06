package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysRole;
import com.example.demo.dept.mapper.SysRoleMapper;
import com.example.demo.dept.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 角色业务服务实现类
 */
@Service
public class SysRoleServiceImpl implements SysRoleService {

    @Autowired
    private SysRoleMapper sysRoleMapper;

    /**
     * 条件查询角色列表
     * @param sysRole
     * @return 角色列表
     */
    @Override
    public List<SysRole> getAllRoles(SysRole sysRole) {
        return sysRoleMapper.selectAll(sysRole);
    }

    /**
     * 根据 ID 查询角色
     * @param id 角色 ID
     * @return 角色信息
     */
    @Override
    public SysRole getRoleById(Integer id) {
        return sysRoleMapper.selectById(id);
    }

    /**
     * 新增角色
     * @param sysRole 角色对象
     * @return true 成功，false 失败
     */
    @Override
    public boolean addRole(SysRole sysRole) {
        return sysRoleMapper.insert(sysRole) > 0;
    }

    /**
     * 修改角色
     * @param sysRole 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @Override
    public boolean updateRole(SysRole sysRole) {
        return sysRoleMapper.update(sysRole) > 0;
    }

    /**
     * 根据 ID 删除角色
     * @param id 角色 ID
     * @return true 成功，false 失败
     */
    @Override
    public boolean deleteRole(Integer id) {
        return sysRoleMapper.deleteById(id) > 0;
    }
}