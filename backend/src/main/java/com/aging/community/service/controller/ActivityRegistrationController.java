package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.Activity;
import com.aging.community.service.entity.ActivityRegistration;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.ActivityRegistrationRepository;
import com.aging.community.service.repository.ActivityRepository;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 活动报名管理控制器
 * 负责处理活动报名、取消、查询及管理员对报名记录的管理操作
 */
@RestController
@RequestMapping("/api/activity-registrations")
public class ActivityRegistrationController {

    @Autowired
    private ActivityRegistrationRepository registrationRepository;

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 管理员分页查询全部报名记录
     * @param page 页码，默认1
     * @param size 每页数量，默认10
     * @param activityTitle 活动标题模糊查询（可选）
     * @return 分页报名记录列表
     */
    @GetMapping("/all")
    public Result<Page<Map<String, Object>>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String activityTitle) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<ActivityRegistration> registrations;
        if (activityTitle != null && !activityTitle.isEmpty()) {
            List<Long> activityIds = activityRepository.findByTitleContaining(activityTitle, Pageable.unpaged())
                    .stream().map(Activity::getId).toList();
            registrations = registrationRepository.findByActivityIdsOrderByCreateTimeDesc(activityIds, pageable);
        } else {
            registrations = registrationRepository.findAllByOrderByCreateTimeDesc(pageable);
        }
        List<Map<String, Object>> content = new ArrayList<>();
        for (ActivityRegistration reg : registrations.getContent()) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", reg.getId());
            item.put("userId", reg.getUserId());
            item.put("activityId", reg.getActivityId());
            item.put("status", reg.getStatus());
            item.put("createTime", reg.getCreateTime());
            userRepository.findById(reg.getUserId()).ifPresent(user -> {
                item.put("userName", user.getRealName());
                item.put("userPhone", user.getPhone());
            });
            activityRepository.findById(reg.getActivityId()).ifPresent(activity -> {
                item.put("activityTitle", activity.getTitle());
                item.put("activityType", activity.getType());
            });
            content.add(item);
        }
        Page<Map<String, Object>> result = new org.springframework.data.domain.PageImpl<>(content, pageable, registrations.getTotalElements());
        return Result.success(result);
    }

    /**
     * 管理员删除报名记录
     * @param id 报名记录ID
     * @return 操作结果
     */
    @DeleteMapping("/admin/{id}")
    public Result<Void> deleteByAdmin(@PathVariable Long id) {
        ActivityRegistration registration = registrationRepository.findById(id).orElse(null);
        if (registration == null) {
            return Result.error("报名记录不存在");
        }
        if ("已报名".equals(registration.getStatus())) {
            activityRepository.findById(registration.getActivityId()).ifPresent(activity -> {
                int current = activity.getCurrentParticipants() != null ? activity.getCurrentParticipants() : 0;
                activity.setCurrentParticipants(Math.max(0, current - 1));
                activityRepository.save(activity);
            });
        }
        registrationRepository.deleteById(id);
        return Result.success();
    }

    /**
     * 用户报名参加活动
     * @param body 报名请求，包含userId和activityId
     * @return 创建的报名记录
     */
    @PostMapping
    public Result<ActivityRegistration> register(@RequestBody Map<String, Long> body) {
        Long userId = body.get("userId");
        Long activityId = body.get("activityId");

        Activity activity = activityRepository.findById(activityId).orElse(null);
        if (activity == null) {
            return Result.error("活动不存在");
        }
        if (!"报名中".equals(activity.getStatus())) {
            return Result.error("该活动当前不可报名");
        }
        if (activity.getMaxParticipants() != null
                && activity.getCurrentParticipants() >= activity.getMaxParticipants()) {
            return Result.error("报名人数已满");
        }
        if (registrationRepository.findByUserIdAndActivityId(userId, activityId).isPresent()) {
            return Result.error("您已报名该活动");
        }

        ActivityRegistration registration = new ActivityRegistration();
        registration.setUserId(userId);
        registration.setActivityId(activityId);
        registration.setStatus("已报名");
        registrationRepository.save(registration);

        activity.setCurrentParticipants((activity.getCurrentParticipants() != null ? activity.getCurrentParticipants() : 0) + 1);
        activityRepository.save(activity);

        return Result.success(registration);
    }

    /**
     * 查询用户的报名列表
     * @param userId 用户ID
     * @return 报名记录列表（含活动详情）
     */
    @GetMapping("/user/{userId}")
    public Result<List<Map<String, Object>>> getUserRegistrations(@PathVariable Long userId) {
        List<ActivityRegistration> registrations = registrationRepository.findByUserIdOrderByCreateTimeDesc(userId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (ActivityRegistration reg : registrations) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", reg.getId());
            item.put("userId", reg.getUserId());
            item.put("activityId", reg.getActivityId());
            item.put("status", reg.getStatus());
            item.put("createTime", reg.getCreateTime());

            activityRepository.findById(reg.getActivityId()).ifPresent(activity -> {
                item.put("activityTitle", activity.getTitle());
                item.put("activityType", activity.getType());
                item.put("activityLocation", activity.getLocation());
                item.put("activityStartTime", activity.getStartTime());
                item.put("activityEndTime", activity.getEndTime());
                item.put("activityStatus", activity.getStatus());
            });
            result.add(item);
        }
        return Result.success(result);
    }

    /**
     * 用户取消报名
     * @param id 报名记录ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> cancel(@PathVariable Long id) {
        ActivityRegistration registration = registrationRepository.findById(id).orElse(null);
        if (registration == null) {
            return Result.error("报名记录不存在");
        }
        if (!"已报名".equals(registration.getStatus())) {
            return Result.error("该报名记录已取消");
        }

        registration.setStatus("已取消");
        registrationRepository.save(registration);

        activityRepository.findById(registration.getActivityId()).ifPresent(activity -> {
            int current = activity.getCurrentParticipants() != null ? activity.getCurrentParticipants() : 0;
            activity.setCurrentParticipants(Math.max(0, current - 1));
            activityRepository.save(activity);
        });

        return Result.success();
    }

    /**
     * 检查用户是否已报名指定活动
     * @param userId 用户ID
     * @param activityId 活动ID
     * @return 是否已报名
     */
    @GetMapping("/check")
    public Result<Boolean> check(@RequestParam Long userId, @RequestParam Long activityId) {
        boolean exists = registrationRepository.findByUserIdAndActivityId(userId, activityId)
                .map(r -> "已报名".equals(r.getStatus()))
                .orElse(false);
        return Result.success(exists);
    }
}
