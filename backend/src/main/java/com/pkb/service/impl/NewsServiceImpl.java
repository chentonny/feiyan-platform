package com.pkb.service.impl;

import com.pkb.entity.News;
import com.pkb.mapper.NewsMapper;
import com.pkb.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NewsServiceImpl implements NewsService {
    
    @Autowired
    private NewsMapper newsMapper;
    
    @Override
    public News findById(Long id) {
        return newsMapper.findById(id);
    }
    
    @Override
    public List<News> findAll() {
        return newsMapper.findAll();
    }
    
    @Override
    public List<News> findByCategory(String category) {
        return newsMapper.findByCategory(category);
    }
    
    @Override
    public List<News> search(String keyword, String category, String tag) {
        return newsMapper.search(keyword, category, tag);
    }
    
    @Override
    public List<News> searchForAdmin(String keyword) {
        return newsMapper.searchForAdmin(keyword);
    }
    
    @Override
    public List<News> findByPage(Integer page, Integer pageSize) {
        int offset = (page - 1) * pageSize;
        return newsMapper.findByPage(offset, pageSize);
    }
    
    @Override
    public int countAll() {
        return newsMapper.countAll();
    }
    
    @Override
    public boolean save(News news) {
        return newsMapper.insert(news) > 0;
    }
    
    @Override
    public boolean update(News news) {
        return newsMapper.update(news) > 0;
    }
    
    @Override
    public boolean deleteById(Long id) {
        return newsMapper.deleteById(id) > 0;
    }
    
    @Override
    public boolean updateStatus(Long id, Integer status) {
        return newsMapper.updateStatus(id, status) > 0;
    }
    
    @Override
    public void incrementViewCount(Long id) {
        newsMapper.incrementViewCount(id);
    }
}
