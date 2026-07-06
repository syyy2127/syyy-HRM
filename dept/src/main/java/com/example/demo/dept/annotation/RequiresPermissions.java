package com.example.demo.dept.annotation;

import java.lang.annotation.*;

/**
 * 权限校验注解
 * 标注在 Controller 的方法或类上，用于声明访问该接口所需的权限标识。
 * 配合 AOP 切面或拦截器，在请求处理前校验当前用户是否具备指定权限。
 */
@Target({ElementType.METHOD, ElementType.TYPE}) // 可作用于方法或类
@Retention(RetentionPolicy.RUNTIME)            // 运行时保留，供 AOP 读取
@Documented
public @interface RequiresPermissions {
    String[] value();
}