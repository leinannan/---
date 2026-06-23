package com.aging.community.service.repository;

import com.aging.community.service.entity.ForumPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ForumPostRepository extends JpaRepository<ForumPost, Long> {

    @Query("SELECT p FROM ForumPost p WHERE " +
            "(:keyword IS NULL OR :keyword = '' OR p.title LIKE CONCAT('%', :keyword, '%') OR p.content LIKE CONCAT('%', :keyword, '%')) " +
            "ORDER BY p.isPinned DESC, p.createTime DESC")
    Page<ForumPost> searchPosts(@Param("keyword") String keyword, Pageable pageable);

    List<ForumPost> findByUserIdOrderByCreateTimeDesc(Long userId);
}
