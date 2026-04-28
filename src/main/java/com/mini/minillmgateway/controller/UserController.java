package com.mini.minillmgateway.controller;

import com.mini.minillmgateway.dto.Result;
import com.mini.minillmgateway.entity.User;
import com.mini.minillmgateway.service.UserService;
import com.mini.minillmgateway.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> req) {
        return userService.login(req.get("username"), req.get("password"))
                .map(user -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("token", JwtUtil.generateToken(user.getUsername()));
                    return Result.success(map);
                })
                .orElse(Result.error(401, "用户名或密码错误"));
    }

    @PostMapping("/register")
    public Result<Map<String, Object>> register(@RequestBody Map<String, String> req) {
        String username = req.get("username");
        String rawPassword = req.get("password");

        if (userService.findByUsername(username).isPresent()) {
            return Result.error(400, "用户名已存在");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        userService.save(user);

        return Result.success(Map.of("message", "注册成功"));
    }
}