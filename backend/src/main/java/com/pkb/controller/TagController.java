package com.pkb.controller;

import com.pkb.common.Result;
import com.pkb.entity.Tag;
import com.pkb.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tags")
@CrossOrigin
public class TagController {
    
    @Autowired
    private TagService tagService;
    
    @GetMapping
    public Result<List<Tag>> list() {
        return Result.success(tagService.findAll());
    }
    
    @GetMapping("/{id}")
    public Result<Tag> getById(@PathVariable Long id) {
        return Result.success(tagService.findById(id));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody Tag tag) {
        boolean success = tagService.save(tag);
        return success ? Result.success("保存成功") : Result.error("保存失败");
    }
    
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody Tag tag) {
        tag.setId(id);
        boolean success = tagService.update(tag);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = tagService.deleteById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
}
