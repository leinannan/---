package com.aging.community.service.repository;

import com.aging.community.service.entity.ActivityRegistration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ActivityRegistrationRepository extends JpaRepository<ActivityRegistration, Long> {

    Optional<ActivityRegistration> findByUserIdAndActivityId(Long userId, Long activityId);

    List<ActivityRegistration> findByUserIdOrderByCreateTimeDesc(Long userId);

    List<ActivityRegistration> findByActivityId(Long activityId);

    long countByActivityIdAndStatus(Long activityId, String status);

    Page<ActivityRegistration> findAllByOrderByCreateTimeDesc(Pageable pageable);

    @Query("SELECT r FROM ActivityRegistration r WHERE r.activityId IN :activityIds ORDER BY r.createTime DESC")
    Page<ActivityRegistration> findByActivityIdsOrderByCreateTimeDesc(@Param("activityIds") List<Long> activityIds, Pageable pageable);

    @Query("SELECT FUNCTION('DATE', r.createTime) as date, COUNT(r) as cnt FROM ActivityRegistration r WHERE r.createTime >= :startDate AND r.status = '已报名' GROUP BY FUNCTION('DATE', r.createTime) ORDER BY date")
    List<Object[]> countByDateGrouped(@Param("startDate") LocalDateTime startDate);
}
