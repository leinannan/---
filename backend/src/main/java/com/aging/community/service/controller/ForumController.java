package com.aging.community.service.controller;

import com.aging.community.service.dto.ForumCommentRequest;
import com.aging.community.service.dto.ForumPostRequest;
import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.ForumComment;
import com.aging.community.service.entity.ForumPost;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.ForumCommentRepository;
import com.aging.community.service.repository.ForumPostRepository;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 医患论坛管理控制器
 * 负责处理论坛帖子和评论的发布、查询、置顶、加精和删除操作
 */
@RestController
@RequestMapping("/api/forum")
public class ForumController {

    @Autowired
    private ForumPostRepository forumPostRepository;

    @Autowired
    private ForumCommentRepository forumCommentRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 分页查询帖子列表，置顶帖优先显示
     * @param page 页码，默认1
     * @param size 每页数量，默认10
     * @param keyword 搜索关键词（可选）
     * @return 分页帖子列表
     */
    @GetMapping("/posts")
    public Result<Page<ForumPost>> listPosts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        Page<ForumPost> postPage = forumPostRepository.searchPosts(keyword, PageRequest.of(page - 1, size));
        for (ForumPost post : postPage.getContent()) {
            if (post.getUser() != null) {
                post.getUser().setPassword(null);
            }
        }
        return Result.success(postPage);
    }

    /**
     * 获取帖子详情，同时增加浏览量
     * @param id 帖子ID
     * @return 帖子详情
     */
    @GetMapping("/posts/{id}")
    public Result<ForumPost> getPostDetail(@PathVariable Long id) {
        ForumPost post = forumPostRepository.findById(id).orElse(null);
        if (post == null) {
            return Result.error("帖子不存在");
        }
        post.setViewCount(post.getViewCount() + 1);
        post = forumPostRepository.save(post);
        if (post.getUser() != null) {
            post.getUser().setPassword(null);
        }
        return Result.success(post);
    }

    /**
     * 用户发布帖子
     * @param request 发帖请求，包含用户ID、标题和内容
     * @return 创建的帖子
     */
    @PostMapping("/posts")
    public Result<ForumPost> createPost(@RequestBody ForumPostRequest request) {
        if (request.getUserId() == null) {
            return Result.error("缺少用户信息");
        }
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return Result.error("请输入帖子标题");
        }
        if (request.getContent() == null || request.getContent().trim().isEmpty()) {
            return Result.error("请输入帖子内容");
        }

        User user = userRepository.findById(request.getUserId()).orElse(null);
        if (user == null) {
            return Result.error("用户不存在");
        }
        if (!"用户".equals(user.getRole())) {
            return Result.error("仅用户可以发帖");
        }

        ForumPost post = new ForumPost();
        post.setUser(user);
        post.setTitle(request.getTitle().trim());
        post.setContent(request.getContent().trim());
        post.setViewCount(0);
        post.setCommentCount(0);
        post.setIsPinned(0);
        post.setIsFeatured(0);

        ForumPost saved = forumPostRepository.save(post);
        saved.getUser().setPassword(null);
        return Result.success(saved);
    }

    /**
     * 管理员切换帖子置顶状态
     * @param id 帖子ID
     * @return 更新后的帖子
     */
    @PutMapping("/posts/{id}/pin")
    public Result<ForumPost> togglePin(@PathVariable Long id) {
        ForumPost post = forumPostRepository.findById(id).orElse(null);
        if (post == null) {
            return Result.error("帖子不存在");
        }
        post.setIsPinned(post.getIsPinned() == 1 ? 0 : 1);
        ForumPost saved = forumPostRepository.save(post);
        if (saved.getUser() != null) {
            saved.getUser().setPassword(null);
        }
        return Result.success(saved);
    }

    /**
     * 管理员切换帖子加精状态
     * @param id 帖子ID
     * @return 更新后的帖子
     */
    @PutMapping("/posts/{id}/feature")
    public Result<ForumPost> toggleFeature(@PathVariable Long id) {
        ForumPost post = forumPostRepository.findById(id).orElse(null);
        if (post == null) {
            return Result.error("帖子不存在");
        }
        post.setIsFeatured(post.getIsFeatured() == 1 ? 0 : 1);
        ForumPost saved = forumPostRepository.save(post);
        if (saved.getUser() != null) {
            saved.getUser().setPassword(null);
        }
        return Result.success(saved);
    }

    /**
     * 管理员删除帖子，同时级联删除关联评论
     * @param id 帖子ID
     * @return 操作结果
     */
    @Transactional
    @DeleteMapping("/posts/{id}")
    public Result<Void> deletePost(@PathVariable Long id) {
        ForumPost post = forumPostRepository.findById(id).orElse(null);
        if (post == null) {
            return Result.error("帖子不存在");
        }
        forumCommentRepository.deleteByPostId(id);
        forumPostRepository.deleteById(id);
        return Result.success(null);
    }

    /**
     * 获取帖子的评论列表
     * @param postId 帖子ID
     * @return 评论列表（按创建时间升序）
     */
    @GetMapping("/posts/{postId}/comments")
    public Result<List<ForumComment>> listComments(@PathVariable Long postId) {
        List<ForumComment> comments = forumCommentRepository.findByPostIdOrderByCreateTimeAsc(postId);
        for (ForumComment comment : comments) {
            if (comment.getUser() != null) {
                comment.getUser().setPassword(null);
            }
        }
        return Result.success(comments);
    }

    /**
     * 用户或医生发表评论
     * @param postId 帖子ID
     * @param request 评论请求，包含用户ID和评论内容
     * @return 创建的评论
     */
    @PostMapping("/posts/{postId}/comments")
    public Result<ForumComment> createComment(@PathVariable Long postId, @RequestBody ForumCommentRequest request) {
        if (request.getUserId() == null) {
            return Result.error("缺少用户信息");
        }
        if (request.getContent() == null || request.getContent().trim().isEmpty()) {
            return Result.error("请输入评论内容");
        }

        User user = userRepository.findById(request.getUserId()).orElse(null);
        if (user == null) {
            return Result.error("用户不存在");
        }
        if (!"用户".equals(user.getRole()) && !"医生".equals(user.getRole())) {
            return Result.error("仅用户或医生可以评论");
        }

        ForumPost post = forumPostRepository.findById(postId).orElse(null);
        if (post == null) {
            return Result.error("帖子不存在");
        }

        ForumComment comment = new ForumComment();
        comment.setPost(post);
        comment.setUser(user);
        comment.setContent(request.getContent().trim());
        ForumComment saved = forumCommentRepository.save(comment);

        post.setCommentCount(post.getCommentCount() + 1);
        forumPostRepository.save(post);

        saved.getUser().setPassword(null);
        return Result.success(saved);
    }

    /**
     * 管理员删除评论
     * @param id 评论ID
     * @return 操作结果
     */
    @DeleteMapping("/comments/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        ForumComment comment = forumCommentRepository.findById(id).orElse(null);
        if (comment == null) {
            return Result.error("评论不存在");
        }
        ForumPost post = comment.getPost();
        if (post != null) {
            int count = post.getCommentCount();
            post.setCommentCount(count > 0 ? count - 1 : 0);
            forumPostRepository.save(post);
        }
        forumCommentRepository.deleteById(id);
        return Result.success(null);
    }

    /**
     * 获取用户自己的帖子列表
     * @param userId 用户ID
     * @return 该用户的帖子列表
     */
    @GetMapping("/posts/user/{userId}")
    public Result<List<ForumPost>> getMyPosts(@PathVariable Long userId) {
        List<ForumPost> posts = forumPostRepository.findByUserIdOrderByCreateTimeDesc(userId);
        for (ForumPost post : posts) {
            if (post.getUser() != null) {
                post.getUser().setPassword(null);
            }
        }
        return Result.success(posts);
    }
}
