package com.pkb.controller;

import com.pkb.common.Result;
import com.pkb.entity.News;
import com.pkb.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/news")
@CrossOrigin
public class NewsController {
    
    @Autowired
    private NewsService newsService;
    
    @GetMapping
    public Result<List<News>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String tag) {
        List<News> newsList = newsService.search(keyword, category, tag);
        return Result.success(newsList);
    }
    
    @GetMapping("/admin")
    public Result<List<News>> listForAdmin(
            @RequestParam(required = false) String keyword) {
        List<News> newsList = newsService.searchForAdmin(keyword);
        return Result.success(newsList);
    }
    
    @GetMapping("/page")
    public Result<Map<String, Object>> listByPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        List<News> newsList = newsService.findByPage(page, pageSize);
        int total = newsService.countAll();
        Map<String, Object> data = new HashMap<>();
        data.put("list", newsList);
        data.put("total", total);
        data.put("page", page);
        data.put("pageSize", pageSize);
        return Result.success(data);
    }
    
    @GetMapping("/latest")
    public Result<List<News>> getLatest(@RequestParam(defaultValue = "10") Integer limit) {
        List<News> newsList = newsService.findByPage(1, limit);
        return Result.success(newsList);
    }
    
    @GetMapping("/{id}")
    public Result<News> getById(@PathVariable Long id) {
        News news = newsService.findById(id);
        if (news != null) {
            newsService.incrementViewCount(id);
        }
        return Result.success(news);
    }
    
    @GetMapping("/category/{category}")
    public Result<List<News>> getByCategory(@PathVariable String category) {
        List<News> newsList = newsService.findByCategory(category);
        return Result.success(newsList);
    }
    
    @PostMapping
    public Result<String> save(@RequestBody News news) {
        boolean success = newsService.save(news);
        return success ? Result.success("发布成功") : Result.error("发布失败");
    }
    
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody News news) {
        news.setId(id);
        boolean success = newsService.update(news);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = newsService.deleteById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
    
    @PutMapping("/{id}/status")
    public Result<String> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        boolean success = newsService.updateStatus(id, status);
        return success ? Result.success("状态更新成功") : Result.error("状态更新失败");
    }
}
