package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.HealthArticle;
import com.aging.community.service.repository.HealthArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * 养生资讯管理控制器
 * 负责处理健康资讯的增删改查、分类查询及用户端资讯浏览请求
 */
@RestController
@RequestMapping("/api/health-articles")
public class HealthArticleController {

    @Autowired
    private HealthArticleRepository healthArticleRepository;

    private static final List<String> CATEGORIES = Arrays.asList(
            "饮食养生", "运动健身", "心理健康", "疾病预防", "中医养生", "生活常识"
    );

    /**
     * 管理端分页查询资讯列表
     * @param page 页码，默认1
     * @param size 每页数量，默认10
     * @param title 标题模糊查询（可选）
     * @param category 分类筛选（可选）
     * @return 分页资讯列表
     */
    @GetMapping
    public Result<Page<HealthArticle>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String category) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<HealthArticle> articles;
        boolean hasTitle = title != null && !title.isEmpty();
        boolean hasCategory = category != null && !category.isEmpty();

        if (hasTitle && hasCategory) {
            articles = healthArticleRepository.findByTitleContainingAndCategory(title, category, pageable);
        } else if (hasTitle) {
            articles = healthArticleRepository.findByTitleContaining(title, pageable);
        } else if (hasCategory) {
            articles = healthArticleRepository.findByCategory(category, pageable);
        } else {
            articles = healthArticleRepository.findAll(pageable);
        }
        return Result.success(articles);
    }

    /**
     * 获取资讯详情
     * @param id 资讯ID
     * @return 资讯详情
     */
    @GetMapping("/{id}")
    public Result<HealthArticle> getById(@PathVariable Long id) {
        return Result.success(healthArticleRepository.findById(id).orElse(null));
    }

    /**
     * 新增资讯
     * @param article 资讯信息
     * @return 创建的资讯
     */
    @PostMapping
    public Result<HealthArticle> create(@RequestBody HealthArticle article) {
        article.setViewCount(0);
        article.setPublishDate(LocalDate.now());
        return Result.success(healthArticleRepository.save(article));
    }

    /**
     * 修改资讯
     * @param id 资讯ID
     * @param article 更新的资讯信息
     * @return 更新后的资讯
     */
    @PutMapping("/{id}")
    public Result<HealthArticle> update(@PathVariable Long id, @RequestBody HealthArticle article) {
        HealthArticle existing = healthArticleRepository.findById(id).orElse(null);
        if (existing == null) {
            return Result.error("资讯不存在");
        }
        existing.setTitle(article.getTitle());
        existing.setCategory(article.getCategory());
        existing.setContent(article.getContent());
        existing.setSummary(article.getSummary());
        existing.setAuthor(article.getAuthor());
        return Result.success(healthArticleRepository.save(existing));
    }

    /**
     * 删除资讯
     * @param id 资讯ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        healthArticleRepository.deleteById(id);
        return Result.success();
    }

    /**
     * 获取所有资讯分类
     * @return 分类列表
     */
    @GetMapping("/categories")
    public Result<List<String>> categories() {
        return Result.success(CATEGORIES);
    }

    /**
     * 用户端查询已发布的资讯列表
     * @param page 页码，默认1
     * @param size 每页数量，默认10
     * @param category 分类筛选（可选）
     * @param title 标题模糊查询（可选）
     * @return 分页资讯列表
     */
    @GetMapping("/published")
    public Result<Page<HealthArticle>> publishedList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String title) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<HealthArticle> articles;
        boolean hasCategory = category != null && !category.isEmpty();
        boolean hasTitle = title != null && !title.isEmpty();

        if (hasTitle && hasCategory) {
            articles = healthArticleRepository.findByTitleContainingAndCategory(title, category, pageable);
        } else if (hasTitle) {
            articles = healthArticleRepository.findByTitleContaining(title, pageable);
        } else if (hasCategory) {
            articles = healthArticleRepository.findByCategory(category, pageable);
        } else {
            articles = healthArticleRepository.findAll(pageable);
        }
        return Result.success(articles);
    }

    /**
     * 用户端查看资讯详情并增加浏览次数
     * @param id 资讯ID
     * @return 资讯详情（浏览量已+1）
     */
    @GetMapping("/published/{id}")
    public Result<HealthArticle> publishedDetail(@PathVariable Long id) {
        HealthArticle article = healthArticleRepository.findById(id).orElse(null);
        if (article == null) {
            return Result.error("资讯不存在");
        }
        article.setViewCount(article.getViewCount() + 1);
        return Result.success(healthArticleRepository.save(article));
    }
}
