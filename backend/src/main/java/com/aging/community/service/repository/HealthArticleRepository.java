package com.aging.community.service.repository;

import com.aging.community.service.entity.HealthArticle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface HealthArticleRepository extends JpaRepository<HealthArticle, Long> {

    Page<HealthArticle> findByTitleContaining(String title, Pageable pageable);

    Page<HealthArticle> findByCategory(String category, Pageable pageable);

    Page<HealthArticle> findByTitleContainingAndCategory(String title, String category, Pageable pageable);

    @Query("SELECT FUNCTION('DATE', a.createTime) as date, COUNT(a) as cnt FROM HealthArticle a WHERE a.createTime >= :startDate GROUP BY FUNCTION('DATE', a.createTime) ORDER BY date")
    List<Object[]> countByDateGrouped(@Param("startDate") LocalDateTime startDate);
}
