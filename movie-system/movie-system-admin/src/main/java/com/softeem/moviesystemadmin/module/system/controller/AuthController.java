package com.softeem.moviesystemadmin.module.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.softeem.moviesystemadmin.common.exception.BusinessException;
import com.softeem.moviesystemadmin.common.result.Result;
import com.softeem.moviesystemadmin.common.util.JwtUtil;
import com.softeem.moviesystemadmin.common.util.LoginUserUtil;
import com.softeem.moviesystemadmin.module.system.entity.LoginDto;
import com.softeem.moviesystemadmin.module.system.entity.SysUser;
import com.softeem.moviesystemadmin.module.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AuthController {

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginDto loginDto) {
        System.out.println("Login request received: username=" + loginDto.getUsername() + ", password=" + loginDto.getPassword());
        SysUser user = sysUserService.getOne(new QueryWrapper<SysUser>().eq("username", loginDto.getUsername()));
        System.out.println("User found in DB: " + user);

        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        // 清理数据库中可能因为复制粘贴带来的隐藏换行符或空格
        String dbPassword = user.getPassword();
        if (dbPassword != null) {
            dbPassword = dbPassword.trim();
        }

        boolean match = passwordEncoder.matches(loginDto.getPassword(), dbPassword);

        if (!match) {
            throw new BusinessException("用户名或密码错误");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }

        String token = jwtUtil.generateToken(user.getId());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userInfo", user);

        return Result.success(data);
    }

    @GetMapping("/info")
    public Result<SysUser> getInfo() {
        Long userId = LoginUserUtil.getUserId();
        SysUser user = sysUserService.getById(userId);
        return Result.success(user);
    }

    @PostMapping("/logout")
    public Result<String> logout() {
        // 对于 JWT 这种无状态的鉴权机制，登出其实是由前端自行清除 Token 即可
        // 如果后端有 Redis 缓存 Token 黑名单的需求，可以在这里进行补充处理
        return Result.success("退出成功");
    }
}
