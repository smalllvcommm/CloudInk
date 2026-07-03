package com.cloudink.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cloudink.backend.entity.Category;

import java.util.List;

public interface ICategoryService extends IService<Category> {

    List<Category> findAllActive();

    List<Category> findChildren(Long parentId);
}