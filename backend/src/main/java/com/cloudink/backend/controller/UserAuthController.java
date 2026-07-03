package com.cloudink.backend.controller;

import com.cloudink.backend.entity.Result;
import com.cloudink.backend.entity.SysUser;
import com.cloudink.backend.service.IUserService;
import com.cloudink.backend.utils.JwtUtils;
import jakarta.annotation.Resource;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class UserAuthController {

    @Resource
    IUserService userService;

    @Resource
    PasswordEncoder passwordEncoder;

    @Resource
    JwtUtils jwtUtils;

    @PostMapping("/register")
    public Result<Void> register(@RequestBody RegisterRequest request) {
        if (userService.findSysUserByName(request.getUsername()) != null) {
            return Result.failure(400, "用户名已存在");
        }

        SysUser user = new SysUser();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setRole(1);
        user.setStatus(1);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());

        boolean success = userService.register(user);
        if (success) {
            return Result.success("注册成功");
        }
        return Result.failure(400, "注册失败");
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        SysUser user = userService.findSysUserByName(request.getUsername());
        if (user == null) {
            return Result.unauthorized("用户名或密码错误");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return Result.unauthorized("用户名或密码错误");
        }
        if (user.getStatus() != 1) {
            return Result.forbidden("账号已被禁用");
        }

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(user.getRole() == 0 ? "ADMIN" : "USER"));
        UserDetails userDetails = new User(user.getUsername(), user.getPassword(), authorities);
        String token = jwtUtils.createJwt(userDetails, user.getUsername(), user.getId());

        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("email", user.getEmail());
        data.put("avatar", user.getAvatar());
        data.put("role", user.getRole());
        data.put("token", token);

        return Result.success("登录成功", data);
    }

    public static class RegisterRequest {
        private String username;
        private String password;
        private String email;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}