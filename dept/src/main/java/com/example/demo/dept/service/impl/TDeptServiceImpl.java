package com.example.demo.dept.service.impl;

import com.example.demo.dept.domain.TDept;
import com.example.demo.dept.mapper.TDeptMapper;
import com.example.demo.dept.service.TDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 部门业务服务实现类
 */
@Service
public class TDeptServiceImpl implements TDeptService {

    @Autowired
    private TDeptMapper tDeptMapper;

    /**
     * 查询所有部门
     * @return 部门列表
     */
    @Override
    public List<TDept> findall() {
        return tDeptMapper.findall();
    }

    /**
     * 新增部门
     * @param tDept 部门对象
     * @return 影响行数（1 成功，0 失败）
     */
    @Override
    public int insert(TDept tDept) {
        return tDeptMapper.insert(tDept);
    }

    /**
     * 修改部门
     * @param tDept 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    @Override
    public int update(TDept tDept) {
        return tDeptMapper.update(tDept);
    }

    /**
     * 根据 ID 删除部门
     * @param deptId 部门 ID
     * @return 影响行数（1 成功，0 失败）
     */
    @Override
    public int delete(Integer deptId) {
        return tDeptMapper.delete(deptId);
    }
}
