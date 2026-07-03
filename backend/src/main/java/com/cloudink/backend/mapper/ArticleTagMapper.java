package com.cloudink.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cloudink.backend.entity.ArticleTag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {

    List<Long> findTagIdsByArticleId(@Param("articleId") Long articleId);

    void deleteByArticleId(@Param("articleId") Long articleId);

    void batchInsert(@Param("list") List<ArticleTag> list);
}