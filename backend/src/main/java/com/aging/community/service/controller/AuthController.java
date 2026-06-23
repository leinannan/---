package com.aging.community.service.controller;

import com.aging.community.service.dto.LoginRequest;
import com.aging.community.service.dto.LoginResponse;
import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 认证管理控制器
 * 负责处理用户登录认证相关请求
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    /**
     * 用户登录
     * @param request 登录请求，包含用户名和密码
     * @return 登录成功返回用户基本信息（id、用户名、真实姓名、角色、头像）
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        User user = userRepository.findByUsernameAndPassword(request.getUsername(), request.getPassword());
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        if (user.getStatus() != 1) {
            return Result.error("账号已被禁用");
        }
        LoginResponse response = new LoginResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setRealName(user.getRealName());
        response.setRole(user.getRole());
        response.setAvatar(user.getAvatar());
        return Result.success(response);
    }
}
