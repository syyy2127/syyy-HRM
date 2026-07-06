package com.example.demo.dept.controller;

import com.example.demo.dept.domain.TDept;
import com.example.demo.dept.service.TDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理控制器
 * 提供部门的 CRUD 接口
 */
@RestController
@RequestMapping("/depts")
public class TDeptController {

    @Autowired
    private TDeptService tDeptService;

    /**
     * 查询所有部门
     * @return 部门列表
     */
    @GetMapping("/findall")
    public List<TDept> findall() {
        return tDeptService.findall();
    }

    /**
     * 新增部门
     * @param tDept 部门对象（JSON）
     * @return 影响行数（1 成功，0 失败）
     */
    @PostMapping("/add")
    public int add(@RequestBody TDept tDept) {
        return tDeptService.insert(tDept);
    }

    /**
     * 修改部门
     * @param tDept 包含 ID 及待更新字段
     * @return 影响行数（1 成功，0 失败）
     */
    @PostMapping("/update")
    public int update(@RequestBody TDept tDept) {
        return tDeptService.update(tDept);
    }

    /**
     * 根据 ID 删除部门
     * @param deptId 部门 ID
     * @return 影响行数（1 成功，0 失败）
     */
    @GetMapping("/delete/{deptId}")
    public int delete(@PathVariable Integer deptId) {
        return tDeptService.delete(deptId);
    }
}
