package com.aging.community.service.repository;

import com.aging.community.service.entity.ForumComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ForumCommentRepository extends JpaRepository<ForumComment, Long> {

    List<ForumComment> findByPostIdOrderByCreateTimeAsc(Long postId);

    long countByPostId(Long postId);

    @Modifying
    @Transactional
    @Query("DELETE FROM ForumComment fc WHERE fc.post.id = :postId")
    void deleteByPostId(Long postId);
}
