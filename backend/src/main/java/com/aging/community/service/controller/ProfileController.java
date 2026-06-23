package com.aging.community.service.controller;

import com.aging.community.service.dto.PasswordChangeRequest;
import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.DoctorInfo;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.DoctorInfoRepository;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * 个人中心控制器
 * 负责处理用户个人资料查看、修改、头像上传、密码修改及医生信息管理请求
 */
@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DoctorInfoRepository doctorInfoRepository;

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    /**
     * 获取所有医生信息列表
     * @return 医生信息列表
     */
    @GetMapping("/doctors")
    public Result<List<DoctorInfo>> getAllDoctorInfo() {
        List<DoctorInfo> list = doctorInfoRepository.findAll();
        for (DoctorInfo info : list) {
            if (info.getUser() != null) {
                info.getUser().setPassword(null);
            }
        }
        return Result.success(list);
    }

    /**
     * 获取用户个人资料
     * @param id 用户ID
     * @return 用户信息（密码已清空）
     */
    @GetMapping("/{id}")
    public Result<User> getProfile(@PathVariable Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setPassword(null);
        return Result.success(user);
    }

    /**
     * 更新用户个人资料
     * @param id 用户ID
     * @param user 更新的用户信息
     * @return 更新后的用户信息
     */
    @PutMapping("/{id}")
    public Result<User> updateProfile(@PathVariable Long id, @RequestBody User user) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing == null) {
            return Result.error("用户不存在");
        }
        existing.setRealName(user.getRealName());
        existing.setPhone(user.getPhone());
        existing.setEmail(user.getEmail());
        existing.setAvatar(user.getAvatar());
        User saved = userRepository.save(existing);
        saved.setPassword(null);
        return Result.success(saved);
    }

    /**
     * 上传用户头像
     * @param id 用户ID
     * @param file 头像图片文件
     * @return 头像访问URL
     */
    @PostMapping("/{id}/avatar")
    public Result<String> uploadAvatar(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("请选择文件");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !isImageFile(originalFilename)) {
            return Result.error("仅支持 JPG、PNG、GIF 格式的图片");
        }

        Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        File uploadDirFile = uploadPath.toFile();
        if (!uploadDirFile.exists()) {
            uploadDirFile.mkdirs();
        }

        String extension = getFileExtension(originalFilename);
        String newFilename = "avatar_" + id + "_" + System.currentTimeMillis() + "." + extension;

        User user = userRepository.findById(id).orElse(null);
        if (user != null && user.getAvatar() != null && !user.getAvatar().isEmpty()) {
            String oldFilename = user.getAvatar().substring(user.getAvatar().lastIndexOf("/") + 1);
            File oldFile = uploadPath.resolve(oldFilename).toFile();
            if (oldFile.exists()) {
                oldFile.delete();
            }
        }

        File destFile = uploadPath.resolve(newFilename).toFile();
        file.transferTo(destFile);

        String avatarUrl = "/uploads/" + newFilename;

        if (user != null) {
            user.setAvatar(avatarUrl);
            userRepository.save(user);
        }

        return Result.success(avatarUrl);
    }

    /**
     * 修改用户密码
     * @param id 用户ID
     * @param request 密码修改请求，包含旧密码和新密码
     * @return 操作结果
     */
    @PutMapping("/{id}/password")
    public Result<Void> changePassword(@PathVariable Long id, @RequestBody PasswordChangeRequest request) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return Result.error("用户不存在");
        }
        if (request.getOldPassword() == null || request.getOldPassword().isEmpty()) {
            return Result.error("请输入旧密码");
        }
        if (request.getNewPassword() == null || request.getNewPassword().isEmpty()) {
            return Result.error("请输入新密码");
        }
        if (!user.getPassword().equals(request.getOldPassword())) {
            return Result.error("旧密码不正确");
        }
        if (request.getNewPassword().length() < 3 || request.getNewPassword().length() > 20) {
            return Result.error("新密码长度应在3-20位之间");
        }
        user.setPassword(request.getNewPassword());
        userRepository.save(user);
        return Result.success();
    }

    /**
     * 获取医生详细信息
     * @param id 用户ID
     * @return 医生信息
     */
    @GetMapping("/{id}/doctor-info")
    public Result<DoctorInfo> getDoctorInfo(@PathVariable Long id) {
        DoctorInfo doctorInfo = doctorInfoRepository.findByUserId(id);
        if (doctorInfo != null && doctorInfo.getUser() != null) {
            doctorInfo.getUser().setPassword(null);
        }
        return Result.success(doctorInfo);
    }

    /**
     * 更新医生信息
     * @param id 用户ID
     * @param doctorInfo 更新的医生信息
     * @return 更新后的医生信息
     */
    @PutMapping("/{id}/doctor-info")
    public Result<DoctorInfo> updateDoctorInfo(@PathVariable Long id, @RequestBody DoctorInfo doctorInfo) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return Result.error("用户不存在");
        }
        DoctorInfo existing = doctorInfoRepository.findByUserId(id);
        if (existing == null) {
            doctorInfo.setId(null);
            doctorInfo.setUser(user);
            DoctorInfo saved = doctorInfoRepository.save(doctorInfo);
            saved.setUser(null);
            return Result.success(saved);
        }
        existing.setGender(doctorInfo.getGender());
        existing.setIntroduction(doctorInfo.getIntroduction());
        existing.setDepartment(doctorInfo.getDepartment());
        existing.setTitle(doctorInfo.getTitle());
        existing.setSpecialty(doctorInfo.getSpecialty());
        existing.setWorkYears(doctorInfo.getWorkYears());
        existing.setWorkPhone(doctorInfo.getWorkPhone());
        DoctorInfo saved = doctorInfoRepository.save(existing);
        saved.setUser(null);
        return Result.success(saved);
    }

    private boolean isImageFile(String filename) {
        String ext = filename.toLowerCase();
        return ext.endsWith(".jpg") || ext.endsWith(".jpeg") || ext.endsWith(".png") || ext.endsWith(".gif");
    }

    private String getFileExtension(String filename) {
        int dotIndex = filename.lastIndexOf(".");
        if (dotIndex > 0) {
            return filename.substring(dotIndex + 1).toLowerCase();
        }
        return "jpg";
    }
}
