package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.SysEmployee;
import com.example.demo.dept.mapper.SysEmployeeMapper;
import com.example.demo.dept.service.SysEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 员工业务服务实现类
 */
@Service
public class SysEmployeeServiceImpl implements SysEmployeeService {

    @Autowired
    private SysEmployeeMapper sysEmployeeMapper;

    /**
     * 条件查询员工列表
     * @param sysEmployee
     * @return 员工列表
     */
    @Override
    public List<SysEmployee> getAllEmployees(SysEmployee sysEmployee) {
        return sysEmployeeMapper.selectAll(sysEmployee);
    }

    /**
     * 根据 ID 查询员工
     * @param id 员工 ID
     * @return 员工信息
     */
    @Override
    public SysEmployee getEmployeeById(Integer id) {
        return sysEmployeeMapper.selectById(id);
    }

    /**
     * 新增员工
     * @param sysEmployee 员工对象
     * @return true 成功，false 失败
     */
    @Override
    public boolean addEmployee(SysEmployee sysEmployee) {
        return sysEmployeeMapper.insert(sysEmployee) > 0;
    }

    /**
     * 修改员工
     * @param sysEmployee 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @Override
    public boolean updateEmployee(SysEmployee sysEmployee) {
        return sysEmployeeMapper.update(sysEmployee) > 0;
    }

    /**
     * 根据 ID 删除员工
     * @param id 员工 ID
     * @return true 成功，false 失败
     */
    @Override
    public boolean deleteEmployee(Integer id) {
        return sysEmployeeMapper.deleteById(id) > 0;
    }

    /**
     * 根据用户名查询员工
     * @param username 用户名
     * @return 员工信息，不存在返回 null
     */
    @Override
    public SysEmployee getEmployeeByUsername(String username) {
        return sysEmployeeMapper.findByUsername(username);
    }
}
