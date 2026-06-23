package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.Activity;
import com.aging.community.service.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 数据统计控制器
 * 负责处理系统数据的统计汇总，包括数据概览、趋势分析和分类统计请求
 */
@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HealthArticleRepository healthArticleRepository;

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ActivityRegistrationRepository activityRegistrationRepository;

    /**
     * 获取系统数据概览
     * @return 包含用户数、医生数、文章数、活动数的统计结果
     */
    @GetMapping("/overview")
    public Result<Map<String, Object>> overview() {
        Map<String, Object> data = new HashMap<>();
        data.put("userCount", userRepository.countByRole("用户"));
        data.put("doctorCount", userRepository.countByRole("医生"));
        data.put("articleCount", healthArticleRepository.count());
        data.put("activityCount", activityRepository.count());
        return Result.success(data);
    }

    /**
     * 获取近10天预约和活动报名趋势数据
     * @return 包含日期列表、预约数量和报名数量的趋势数据
     */
    @GetMapping("/trend")
    public Result<Map<String, Object>> trend() {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(9);

        Map<String, Object> data = new LinkedHashMap<>();
        List<String> dates = new ArrayList<>();
        List<Integer> appointments = new ArrayList<>();
        List<Integer> registrations = new ArrayList<>();

        Map<String, Long> apptMap = new LinkedHashMap<>();
        for (Object[] row : appointmentRepository.countByDateGrouped(startDate)) {
            apptMap.put(row[0].toString(), (Long) row[1]);
        }

        Map<String, Long> regMap = new LinkedHashMap<>();
        for (Object[] row : activityRegistrationRepository.countByDateGrouped(startDate.atStartOfDay())) {
            regMap.put(row[0].toString(), (Long) row[1]);
        }

        for (int i = 0; i < 10; i++) {
            LocalDate d = startDate.plusDays(i);
            String dateStr = d.toString();
            dates.add(dateStr);
            appointments.add(apptMap.getOrDefault(dateStr, 0L).intValue());
            registrations.add(regMap.getOrDefault(dateStr, 0L).intValue());
        }

        data.put("dates", dates);
        data.put("appointments", appointments);
        data.put("registrations", registrations);
        return Result.success(data);
    }

    /**
     * 获取社区活动分类统计数据
     * @return 各活动类型及其数量列表，按数量降序排列
     */
    @GetMapping("/activity-types")
    public Result<List<Map<String, Object>>> activityTypes() {
        List<Activity> activities = activityRepository.findAll();
        Map<String, Long> typeCount = activities.stream()
                .collect(Collectors.groupingBy(Activity::getType, Collectors.counting()));

        List<Map<String, Object>> result = new ArrayList<>();
        for (Map.Entry<String, Long> entry : typeCount.entrySet()) {
            Map<String, Object> item = new HashMap<>();
            item.put("type", entry.getKey());
            item.put("count", entry.getValue());
            result.add(item);
        }
        result.sort(Comparator.comparingLong(m -> -(Long) m.get("count")));
        return Result.success(result);
    }
}
