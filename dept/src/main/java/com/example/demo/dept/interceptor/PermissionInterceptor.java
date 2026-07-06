package com.example.demo.dept.interceptor;

import com.example.demo.dept.annotation.RequiresPermissions;
import com.example.demo.dept.domain.SysUser;
import com.example.demo.dept.jwt.JwtTokenUtil;
import com.example.demo.dept.service.SysPermissionService;
import com.example.demo.dept.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

/**
 * 权限拦截器
 * 在请求处理前校验用户是否拥有 @RequiresPermissions 注解声明的权限。
 * 管理员（admin）自动放行，普通用户需逐项校验权限标识。
 */
@Component
public class PermissionInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysPermissionService sysPermissionService;

    /**
     * 前置拦截逻辑
     * 1. 判断 handler 是否为 HandlerMethod，非方法请求直接放行
     * 2. 获取方法上的 @RequiresPermissions 注解，若无则放行
     * 3. 从请求头提取 Token 并解析用户名，查询当前用户
     * 4. 若为管理员（admin），放行所有权限
     * 5. 逐项校验用户是否拥有注解中声明的权限，任一缺失则返回 403 并终止请求
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();

        // 检查方法上是否有权限注解
        RequiresPermissions requiresPermissions = method.getAnnotation(RequiresPermissions.class);
        if (requiresPermissions == null) {
            return true;
        }

        // 获取当前用户
        String token = request.getHeader("Authorization").substring(7);
        String username = jwtTokenUtil.extractUsername(token);
        SysUser user = sysUserService.getUserByUsername(username);

        // 管理员拥有所有权限
        if ("admin".equals(user.getUsername())) {
            return true;
        }

        // 检查用户是否拥有所需权限
        String[] permissions = requiresPermissions.value();
        for (String permission : permissions) {
            if (!sysPermissionService.hasPermission(user.getId(), permission)) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("没有访问权限");
                return false;
            }
        }

        return true;
    }
}