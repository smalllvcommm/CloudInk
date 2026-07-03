package com.cloudink.backend.controller;

import com.cloudink.backend.entity.Category;
import com.cloudink.backend.entity.Result;
import com.cloudink.backend.service.ICategoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Resource
    ICategoryService categoryService;

    @PostMapping
    public Result<Category> createCategory(@RequestBody Category category) {
        boolean saved = categoryService.save(category);
        if (saved) {
            return Result.success(category);
        }
        return Result.failure("创建失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        boolean deleted = categoryService.removeById(id);
        if (deleted) {
            return Result.success("删除成功");
        }
        return Result.notFound("分类不存在");
    }

    @PutMapping("/{id}")
    public Result<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        boolean updated = categoryService.updateById(category);
        if (updated) {
            return Result.success(categoryService.getById(id));
        }
        return Result.notFound("分类不存在");
    }

    @GetMapping
    public Result<List<Category>> listCategories() {
        return Result.success(categoryService.findAllActive());
    }

    @GetMapping("/{id}")
    public Result<Category> getCategory(@PathVariable Long id) {
        Category category = categoryService.getById(id);
        if (category != null) {
            return Result.success(category);
        }
        return Result.notFound("分类不存在");
    }
}