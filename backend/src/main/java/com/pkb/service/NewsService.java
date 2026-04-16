package com.pkb.service;

import com.pkb.entity.News;
import java.util.List;
import java.util.Map;

public interface NewsService {
    News findById(Long id);
    List<News> findAll();
    List<News> findByCategory(String category);
    List<News> search(String keyword, String category, String tag);
    List<News> searchForAdmin(String keyword);
    List<News> findByPage(Integer page, Integer pageSize);
    int countAll();
    boolean save(News news);
    boolean update(News news);
    boolean deleteById(Long id);
    boolean updateStatus(Long id, Integer status);
    void incrementViewCount(Long id);
}
