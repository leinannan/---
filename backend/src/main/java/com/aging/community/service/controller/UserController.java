package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 * 负责处理用户信息的增删改查请求，仅管理员可用
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    /**
     * 分页查询用户列表
     * @param page 页码，默认1
     * @param size 每页数量，默认10
     * @param username 用户名模糊查询（可选）
     * @param role 角色筛选（可选）
     * @return 分页用户列表
     */
    @GetMapping
    public Result<Page<User>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String role) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<User> users;
        if (username != null && !username.isEmpty() && role != null && !role.isEmpty()) {
            users = userRepository.findByUsernameContainingAndRole(username, role, pageable);
        } else if (username != null && !username.isEmpty()) {
            users = userRepository.findByUsernameContaining(username, pageable);
        } else if (role != null && !role.isEmpty()) {
            users = userRepository.findByRole(role, pageable);
        } else {
            users = userRepository.findAll(pageable);
        }
        return Result.success(users);
    }

    /**
     * 获取所有用户列表
     * @return 全部用户列表
     */
    @GetMapping("/all")
    public Result<List<User>> listAll() {
        return Result.success(userRepository.findAll());
    }

    /**
     * 根据ID获取用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.success(userRepository.findById(id).orElse(null));
    }

    /**
     * 创建新用户
     * @param user 用户信息
     * @return 创建成功的用户
     */
    @PostMapping
    public Result<User> create(@RequestBody User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return Result.error("用户名已存在");
        }
        user.setStatus(1);
        return Result.success(userRepository.save(user));
    }

    /**
     * 更新用户信息
     * @param id 用户ID
     * @param user 更新的用户信息
     * @return 更新后的用户信息
     */
    @PutMapping("/{id}")
    public Result<User> update(@PathVariable Long id, @RequestBody User user) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing == null) {
            return Result.error("用户不存在");
        }
        if (!existing.getUsername().equals(user.getUsername()) && userRepository.existsByUsername(user.getUsername())) {
            return Result.error("用户名已存在");
        }
        existing.setUsername(user.getUsername());
        existing.setRealName(user.getRealName());
        existing.setPhone(user.getPhone());
        existing.setEmail(user.getEmail());
        existing.setRole(user.getRole());
        existing.setStatus(user.getStatus());
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existing.setPassword(user.getPassword());
        }
        return Result.success(userRepository.save(existing));
    }

    /**
     * 删除用户
     * @param id 用户ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userRepository.deleteById(id);
        return Result.success();
    }
}
