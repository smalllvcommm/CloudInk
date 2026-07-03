package com.cloudink.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cloudink.backend.entity.Category;
import com.cloudink.backend.mapper.CategoryMapper;
import com.cloudink.backend.service.ICategoryService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {

    @Override
    public List<Category> findAllActive() {
        return getBaseMapper().findAllActive();
    }

    @Override
    public List<Category> findChildren(Long parentId) {
        return getBaseMapper().findChildren(parentId);
    }

    @Override
    public boolean save(Category entity) {
        entity.setCreateTime(LocalDateTime.now());
        entity.setUpdateTime(LocalDateTime.now());
        return super.save(entity);
    }

    @Override
    public boolean updateById(Category entity) {
        entity.setUpdateTime(LocalDateTime.now());
        return super.updateById(entity);
    }
}