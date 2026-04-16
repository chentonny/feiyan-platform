package com.pkb.controller;

import com.pkb.common.Result;
import com.pkb.entity.Category;
import com.pkb.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    @GetMapping
    public Result<List<Category>> list() {
        return Result.success(categoryService.findAll());
    }
    
    @GetMapping("/{id}")
    public Result<Category> getById(@PathVariable Long id) {
        return Result.success(categoryService.findById(id));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody Category category) {
        boolean success = categoryService.save(category);
        return success ? Result.success("保存成功") : Result.error("保存失败");
    }
    
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        boolean success = categoryService.update(category);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = categoryService.deleteById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
}
