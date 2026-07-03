package com.cloudink.backend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cloudink.backend.entity.Article;

import java.util.List;

public interface IArticleService extends IService<Article> {

    IPage<Article> findByCategory(Long categoryId, Integer page, Integer size);

    IPage<Article> search(String keyword, Integer page, Integer size);

    List<Article> findRecentArticles(Integer limit);

    List<Article> findByTag(Long tagId);

    Article findByIdWithTags(Long id);

    boolean saveArticleWithTags(Article article, List<Long> tagIds);

    boolean updateArticleWithTags(Long id, Article article, List<Long> tagIds);

    boolean deleteArticleWithTags(Long id);

    void incrementViews(Long id);
}