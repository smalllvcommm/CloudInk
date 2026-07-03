package com.cloudink.backend.controller;

import com.cloudink.backend.entity.Result;
import com.cloudink.backend.entity.Tag;
import com.cloudink.backend.service.ITagService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    @Resource
    ITagService tagService;

    @PostMapping
    public Result<Tag> createTag(@RequestBody Tag tag) {
        boolean saved = tagService.save(tag);
        if (saved) {
            return Result.success(tag);
        }
        return Result.failure("创建失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteTag(@PathVariable Long id) {
        boolean deleted = tagService.removeById(id);
        if (deleted) {
            return Result.success("删除成功");
        }
        return Result.notFound("标签不存在");
    }

    @PutMapping("/{id}")
    public Result<Tag> updateTag(@PathVariable Long id, @RequestBody Tag tag) {
        tag.setId(id);
        boolean updated = tagService.updateById(tag);
        if (updated) {
            return Result.success(tagService.getById(id));
        }
        return Result.notFound("标签不存在");
    }

    @GetMapping
    public Result<List<Tag>> listTags() {
        return Result.success(tagService.list());
    }

    @GetMapping("/hot")
    public Result<List<Tag>> hotTags(@RequestParam(defaultValue = "10") Integer limit) {
        return Result.success(tagService.findHotTags(limit));
    }

    @GetMapping("/{id}")
    public Result<Tag> getTag(@PathVariable Long id) {
        Tag tag = tagService.getById(id);
        if (tag != null) {
            return Result.success(tag);
        }
        return Result.notFound("标签不存在");
    }
}