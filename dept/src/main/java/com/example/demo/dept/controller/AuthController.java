package com.example.demo.dept.controller;

import com.example.demo.dept.domain.JwtRequest;
import com.example.demo.dept.domain.JwtResponse;
import com.example.demo.dept.domain.SysUser;
import com.example.demo.dept.jwt.JwtTokenUtil;
import com.example.demo.dept.service.SysUserService;
import com.example.demo.dept.service.impl.JwtUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器 - 登录、注册
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private JwtUserDetailsService userDetailsService;

    @Autowired
    private SysUserService sysUserService;

    /**
     * 用户登录，认证成功后返回 JWT Token 及用户信息
     * @param authenticationRequest 包含 username 和 password 的请求体
     * @return 包含 token 和 user 的 Map
     * @throws Exception 用户名或密码错误时抛出
     */
    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody JwtRequest authenticationRequest) throws Exception {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authenticationRequest.getUsername(),
                            authenticationRequest.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            throw new Exception("用户名或密码错误", e);
        }

        final UserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
        final String token = jwtTokenUtil.generateToken(userDetails);

        SysUser user = sysUserService.getUserByUsername(authenticationRequest.getUsername());
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("token", token);
        responseData.put("user", user);

        return ResponseEntity.ok(responseData);
    }

    /**
     * 用户注册
     * @param params 包含 username, password, roleId 的 Map
     * @return 注册成功返回 "注册成功"，失败返回错误信息
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, Object> params) {
        try {
            String username = (String) params.get("username");
            String password = (String) params.get("password");
            Integer roleId = Integer.parseInt(params.get("roleId").toString());

            // 检查用户名
            if (sysUserService.getUserByUsername(username) != null) {
                return ResponseEntity.badRequest().body("用户名已存在");
            }

            // 创建用户
            SysUser user = new SysUser();
            user.setUsername(username);
            user.setPassword(new BCryptPasswordEncoder().encode(password));
            user.setRoleId(roleId);
            user.setStatus("1");

            sysUserService.addUser(user);
            return ResponseEntity.ok("注册成功");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("参数错误: " + e.getMessage());
        }
    }
}
