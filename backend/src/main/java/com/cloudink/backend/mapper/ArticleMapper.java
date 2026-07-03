package com.cloudink.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cloudink.backend.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    IPage<Article> findByCategory(IPage<Article> page, @Param("categoryId") Long categoryId);

    IPage<Article> search(IPage<Article> page, @Param("keyword") String keyword);

    List<Article> findRecentArticles(@Param("limit") Integer limit);

    List<Article> findByTag(@Param("tagId") Long tagId);
}