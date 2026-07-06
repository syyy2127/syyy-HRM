package com.example.demo.dept.service;

import com.example.demo.dept.domain.SysEmployee;

import java.util.List;

/**
 * 员工业务服务接口
 * 定义员工相关的业务方法
 */
public interface SysEmployeeService {

    /**
     * 条件查询员工列表
     * @param sysEmployee
     * @return 员工列表
     */
    List<SysEmployee> getAllEmployees(SysEmployee sysEmployee);

    /**
     * 根据 ID 查询员工
     * @param id 员工 ID
     * @return 员工信息
     */
    SysEmployee getEmployeeById(Integer id);

    /**
     * 新增员工
     * @param sysEmployee 员工对象
     * @return true 成功，false 失败
     */
    boolean addEmployee(SysEmployee sysEmployee);

    /**
     * 修改员工
     * @param sysEmployee 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    boolean updateEmployee(SysEmployee sysEmployee);

    /**
     * 根据 ID 删除员工
     * @param id 员工 ID
     * @return true 成功，false 失败
     */
    boolean deleteEmployee(Integer id);

    /**
     * 根据用户名查询员工
     * @param username 用户名
     * @return 员工信息，不存在返回 null
     */
    SysEmployee getEmployeeByUsername(String username);
}