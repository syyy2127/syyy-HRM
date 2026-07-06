package com.example.demo.dept.mapper;

import com.example.demo.dept.domain.TDept;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 部门 Mapper 接口
 * 提供部门数据的增删改查操作
 */
@Mapper
public interface TDeptMapper {

    /**
     * 查询所有部门
     * @return 部门列表
     */
    List<TDept> findall();

    /**
     * 新增部门
     * @param tDept 部门对象
     * @return 影响行数（1 成功，0 失败）
     */
    int insert(TDept tDept);

    /**
     * 修改部门
     * @param tDept 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    int update(TDept tDept);

    /**
     * 根据 ID 删除部门
     * @param deptId 部门 ID
     * @return 影响行数（1 成功，0 失败）
     */
    int delete(Integer deptId);
}
