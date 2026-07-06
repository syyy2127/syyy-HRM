package com.example.demo.dept.controller;

import com.example.demo.dept.domain.SysEmployee;
import com.example.demo.dept.service.SysEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 员工管理控制器
 * 提供员工的 CRUD 接口
 */
@RestController
@RequestMapping("/employees")
public class SysEmployeeController {

    @Autowired
    private SysEmployeeService sysEmployeeService;

    /**
     * 条件查询员工列表
     * @param sysEmployee
     * @return 员工列表
     */
    @GetMapping("/list")
    public List<SysEmployee> list(SysEmployee sysEmployee) {
        return sysEmployeeService.getAllEmployees(sysEmployee);
    }

    /**
     * 根据 ID 查询员工
     * @param id 员工 ID
     * @return 员工信息
     */
    @GetMapping("/{id}")
    public SysEmployee getById(@PathVariable Integer id) {
        return sysEmployeeService.getEmployeeById(id);
    }

    /**
     * 新增员工
     * @param sysEmployee 员工对象（JSON 格式）
     * @return true 成功，false 失败
     */
    @PostMapping
    public boolean add(@RequestBody SysEmployee sysEmployee) {
        return sysEmployeeService.addEmployee(sysEmployee);
    }

    /**
     * 修改员工
     * @param sysEmployee 包含 ID 及待更新字段
     * @return true 成功，false 失败
     */
    @PutMapping
    public boolean update(@RequestBody SysEmployee sysEmployee) {
        return sysEmployeeService.updateEmployee(sysEmployee);
    }

    /**
     * 根据 ID 删除员工
     * @param id 员工 ID
     * @return true 成功，false 失败
     */
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return sysEmployeeService.deleteEmployee(id);
    }

    /**
     * 根据用户名查询员工
     * @param username
     * @return 员工信息，不存在时返回 404
     */
    @GetMapping("/byUsername/{username}")
    public ResponseEntity<?> getByUsername(@PathVariable String username) {
        try {
            String decodedUsername = URLDecoder.decode(username, StandardCharsets.UTF_8.name());
            SysEmployee employee = sysEmployeeService.getEmployeeByUsername(decodedUsername);
            if (employee == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(employee);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("查询失败: " + e.getMessage());
        }
    }
}
