package com.cloudink.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cloudink.backend.entity.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TagMapper extends BaseMapper<Tag> {

    List<Tag> findHotTags(@Param("limit") Integer limit);

    Tag findByName(@Param("name") String name);
}