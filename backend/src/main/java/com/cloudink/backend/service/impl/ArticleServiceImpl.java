package com.cloudink.backend.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cloudink.backend.entity.Article;
import com.cloudink.backend.entity.ArticleTag;
import com.cloudink.backend.mapper.ArticleMapper;
import com.cloudink.backend.mapper.ArticleTagMapper;
import com.cloudink.backend.service.IArticleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements IArticleService {

    @Resource
    ArticleTagMapper articleTagMapper;

    @Override
    public IPage<Article> findByCategory(Long categoryId, Integer page, Integer size) {
        IPage<Article> pageParam = new Page<>(page, size);
        return getBaseMapper().findByCategory(pageParam, categoryId);
    }

    @Override
    public IPage<Article> search(String keyword, Integer page, Integer size) {
        IPage<Article> pageParam = new Page<>(page, size);
        return getBaseMapper().search(pageParam, keyword);
    }

    @Override
    public List<Article> findRecentArticles(Integer limit) {
        return getBaseMapper().findRecentArticles(limit);
    }

    @Override
    public List<Article> findByTag(Long tagId) {
        return getBaseMapper().findByTag(tagId);
    }

    @Override
    public Article findByIdWithTags(Long id) {
        Article article = getById(id);
        if (article != null) {
            List<Long> tagIds = articleTagMapper.findTagIdsByArticleId(id);
        }
        return article;
    }

    @Override
    @Transactional
    public boolean saveArticleWithTags(Article article, List<Long> tagIds) {
        article.setViews(0);
        article.setLikes(0);
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        boolean saved = save(article);
        if (saved && tagIds != null && !tagIds.isEmpty()) {
            List<ArticleTag> articleTags = new ArrayList<>();
            for (Long tagId : tagIds) {
                ArticleTag at = new ArticleTag();
                at.setArticleId(article.getId());
                at.setTagId(tagId);
                articleTags.add(at);
            }
            articleTagMapper.batchInsert(articleTags);
        }
        return saved;
    }

    @Override
    @Transactional
    public boolean updateArticleWithTags(Long id, Article article, List<Long> tagIds) {
        article.setId(id);
        article.setUpdateTime(LocalDateTime.now());
        boolean updated = updateById(article);
        if (updated) {
            articleTagMapper.deleteByArticleId(id);
            if (tagIds != null && !tagIds.isEmpty()) {
                List<ArticleTag> articleTags = new ArrayList<>();
                for (Long tagId : tagIds) {
                    ArticleTag at = new ArticleTag();
                    at.setArticleId(id);
                    at.setTagId(tagId);
                    articleTags.add(at);
                }
                articleTagMapper.batchInsert(articleTags);
            }
        }
        return updated;
    }

    @Override
    @Transactional
    public boolean deleteArticleWithTags(Long id) {
        articleTagMapper.deleteByArticleId(id);
        return removeById(id);
    }

    @Override
    public void incrementViews(Long id) {
        Article article = getById(id);
        if (article != null) {
            article.setViews(article.getViews() + 1);
            updateById(article);
        }
    }
}