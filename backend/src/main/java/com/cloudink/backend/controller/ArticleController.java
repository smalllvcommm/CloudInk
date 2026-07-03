package com.cloudink.backend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cloudink.backend.entity.Article;
import com.cloudink.backend.entity.Result;
import com.cloudink.backend.service.IArticleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    @Resource
    IArticleService articleService;

    @PostMapping
    public Result<Article> createArticle(@RequestBody Map<String, Object> request) {
        Article article = new Article();
        article.setTitle((String) request.get("title"));
        article.setContent((String) request.get("content"));
        article.setSummary((String) request.get("summary"));
        
        Object categoryIdObj = request.get("categoryId");
        if (categoryIdObj != null) {
            article.setCategoryId(((Number) categoryIdObj).longValue());
        }
        
        Object userIdObj = request.get("userId");
        if (userIdObj != null) {
            article.setUserId(((Number) userIdObj).longValue());
        } else {
            article.setUserId(1L);
        }
        
        article.setStatus((String) request.get("status"));
        article.setCover((String) request.get("cover"));

        @SuppressWarnings("unchecked")
        List<Long> tagIds = (List<Long>) request.get("tagIds");

        boolean saved = articleService.saveArticleWithTags(article, tagIds);
        if (saved) {
            return Result.success(article);
        }
        return Result.failure("创建失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteArticle(@PathVariable Long id) {
        boolean deleted = articleService.deleteArticleWithTags(id);
        if (deleted) {
            return Result.success("删除成功");
        }
        return Result.notFound("文章不存在");
    }

    @PutMapping("/{id}")
    public Result<Article> updateArticle(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        Article article = new Article();
        if (request.containsKey("title")) article.setTitle((String) request.get("title"));
        if (request.containsKey("content")) article.setContent((String) request.get("content"));
        if (request.containsKey("summary")) article.setSummary((String) request.get("summary"));
        if (request.containsKey("categoryId")) {
            Object categoryIdObj = request.get("categoryId");
            if (categoryIdObj != null) {
                article.setCategoryId(((Number) categoryIdObj).longValue());
            }
        }
        if (request.containsKey("status")) article.setStatus((String) request.get("status"));
        if (request.containsKey("cover")) article.setCover((String) request.get("cover"));

        @SuppressWarnings("unchecked")
        List<Long> tagIds = (List<Long>) request.get("tagIds");

        boolean updated = articleService.updateArticleWithTags(id, article, tagIds);
        if (updated) {
            return Result.success(articleService.getById(id));
        }
        return Result.notFound("文章不存在");
    }

    @GetMapping
    public Result<IPage<Article>> listArticles(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {

        if (categoryId != null && categoryId > 0) {
            return Result.success(articleService.findByCategory(categoryId, page, size));
        }
        if (keyword != null && !keyword.isEmpty()) {
            return Result.success(articleService.search(keyword, page, size));
        }

        IPage<Article> articlePage = articleService.page(
                new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(page, size));
        return Result.success(articlePage);
    }

    @GetMapping("/recent")
    public Result<List<Article>> recentArticles(@RequestParam(defaultValue = "5") Integer limit) {
        return Result.success(articleService.findRecentArticles(limit));
    }

    @GetMapping("/{id}")
    public Result<Article> getArticle(@PathVariable Long id) {
        articleService.incrementViews(id);
        Article article = articleService.findByIdWithTags(id);
        if (article != null) {
            return Result.success(article);
        }
        return Result.notFound("文章不存在");
    }
}