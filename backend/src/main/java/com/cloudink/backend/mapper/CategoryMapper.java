package com.cloudink.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cloudink.backend.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    List<Category> findAllActive();

    List<Category> findChildren(@Param("parentId") Long parentId);
}