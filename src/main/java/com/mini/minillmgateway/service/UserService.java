package com.mini.minillmgateway.service;

import com.mini.minillmgateway.entity.User;
import com.mini.minillmgateway.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 登录方法：使用 BCrypt 匹配密码
    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> passwordEncoder.matches(password, u.getPassword()));
    }

    // 根据用户名查询（供注册时检查重复）
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // 保存用户（供注册使用）
    public User save(User user) {
        return userRepository.save(user);
    }
}