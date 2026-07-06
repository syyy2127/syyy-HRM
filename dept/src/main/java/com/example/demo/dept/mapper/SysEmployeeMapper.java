package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.SysEmployee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 员工 Mapper 接口
 * 提供员工数据的增删改查操作
 */
@Mapper
public interface SysEmployeeMapper {

    /**
     * 条件查询员工列表
     * @param sysEmployee
     * @return 员工列表
     */
    List<SysEmployee> selectAll(SysEmployee sysEmployee);

    /**
     * 根据 ID 查询员工
     * @param id 员工 ID
     * @return 员工信息
     */
    SysEmployee selectById(Integer id);

    /**
     * 新增员工
     * @param sysEmployee 员工对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(SysEmployee sysEmployee);

    /**
     * 修改员工
     * @param sysEmployee 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    int update(SysEmployee sysEmployee);

    /**
     * 根据 ID 删除员工
     * @param id 员工 ID
     * @return 影响行数（1 成功，0 失败）
     */
    int deleteById(Integer id);

    /**
     * 根据用户名查询员工
     * @param username 用户名
     * @return 员工信息，不存在则返回 null
     */
    SysEmployee findByUsername(String username);
}
