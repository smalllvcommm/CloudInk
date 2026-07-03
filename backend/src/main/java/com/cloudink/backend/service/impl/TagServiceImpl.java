package com.cloudink.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cloudink.backend.entity.Tag;
import com.cloudink.backend.mapper.TagMapper;
import com.cloudink.backend.service.ITagService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements ITagService {

    @Override
    public List<Tag> findHotTags(Integer limit) {
        return getBaseMapper().findHotTags(limit);
    }

    @Override
    public Tag findByName(String name) {
        return getBaseMapper().findByName(name);
    }

    @Override
    public boolean createTagIfNotExists(String name) {
        Tag existing = findByName(name);
        if (existing != null) {
            return true;
        }
        Tag tag = new Tag();
        tag.setName(name);
        tag.setColor(getRandomColor());
        tag.setCount(0);
        tag.setCreateTime(LocalDateTime.now());
        return save(tag);
    }

    private String getRandomColor() {
        String[] colors = {"#FF6B6B", "#4ECDC4", "#45B7D1", "#96CEB4", "#FFEAA7", "#DDA0DD", "#98D8C8", "#F7DC6F"};
        return colors[(int) (Math.random() * colors.length)];
    }
}