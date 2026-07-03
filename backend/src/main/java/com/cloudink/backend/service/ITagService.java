package com.cloudink.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cloudink.backend.entity.Tag;

import java.util.List;

public interface ITagService extends IService<Tag> {

    List<Tag> findHotTags(Integer limit);

    Tag findByName(String name);

    boolean createTagIfNotExists(String name);
}