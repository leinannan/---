package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.Activity;
import com.aging.community.service.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * 社区活动管理控制器
 * 负责处理社区活动的增删改查及活动类型查询请求
 */
@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    @Autowired
    private ActivityRepository activityRepository;

    private static final List<String> TYPES = Arrays.asList(
            "文体活动", "健康讲座", "志愿公益", "社交联谊", "兴趣学习"
    );

    /**
     * 分页查询活动列表
     * @param page 页码，默认1
     * @param size 每页数量，默认10
     * @param title 活动标题模糊查询（可选）
     * @param type 活动类型筛选（可选）
     * @param status 活动状态筛选（可选）
     * @return 分页活动列表
     */
    @GetMapping
    public Result<Page<Activity>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<Activity> activities;
        boolean hasTitle = title != null && !title.isEmpty();
        boolean hasType = type != null && !type.isEmpty();
        boolean hasStatus = status != null && !status.isEmpty();

        if (hasTitle && hasType && hasStatus) {
            activities = activityRepository.findByTitleContainingAndTypeAndStatus(title, type, status, pageable);
        } else if (hasTitle && hasType) {
            activities = activityRepository.findByTitleContainingAndType(title, type, pageable);
        } else if (hasTitle && hasStatus) {
            activities = activityRepository.findByTitleContainingAndStatus(title, status, pageable);
        } else if (hasType && hasStatus) {
            activities = activityRepository.findByTypeAndStatus(type, status, pageable);
        } else if (hasTitle) {
            activities = activityRepository.findByTitleContaining(title, pageable);
        } else if (hasType) {
            activities = activityRepository.findByType(type, pageable);
        } else if (hasStatus) {
            activities = activityRepository.findByStatus(status, pageable);
        } else {
            activities = activityRepository.findAll(pageable);
        }
        return Result.success(activities);
    }

    /**
     * 获取活动详情
     * @param id 活动ID
     * @return 活动详情
     */
    @GetMapping("/{id}")
    public Result<Activity> getById(@PathVariable Long id) {
        return Result.success(activityRepository.findById(id).orElse(null));
    }

    /**
     * 新增活动
     * @param activity 活动信息
     * @return 创建的活动
     */
    @PostMapping
    public Result<Activity> create(@RequestBody Activity activity) {
        activity.setStatus("报名中");
        activity.setViewCount(0);
        activity.setCurrentParticipants(0);
        return Result.success(activityRepository.save(activity));
    }

    /**
     * 修改活动
     * @param id 活动ID
     * @param activity 更新的活动信息
     * @return 更新后的活动
     */
    @PutMapping("/{id}")
    public Result<Activity> update(@PathVariable Long id, @RequestBody Activity activity) {
        Activity existing = activityRepository.findById(id).orElse(null);
        if (existing == null) {
            return Result.error("活动不存在");
        }
        existing.setTitle(activity.getTitle());
        existing.setType(activity.getType());
        existing.setDescription(activity.getDescription());
        existing.setLocation(activity.getLocation());
        existing.setStartTime(activity.getStartTime());
        existing.setEndTime(activity.getEndTime());
        existing.setMaxParticipants(activity.getMaxParticipants());
        existing.setContactPhone(activity.getContactPhone());
        existing.setOrganizer(activity.getOrganizer());
        if (activity.getStatus() != null && !activity.getStatus().isEmpty()) {
            existing.setStatus(activity.getStatus());
        }
        return Result.success(activityRepository.save(existing));
    }

    /**
     * 删除活动
     * @param id 活动ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        activityRepository.deleteById(id);
        return Result.success();
    }

    /**
     * 获取所有活动类型
     * @return 活动类型列表
     */
    @GetMapping("/types")
    public Result<List<String>> types() {
        return Result.success(TYPES);
    }
}
