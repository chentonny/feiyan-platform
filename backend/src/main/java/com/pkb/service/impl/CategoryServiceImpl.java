package com.pkb.service.impl;

import com.pkb.entity.Category;
import com.pkb.mapper.CategoryMapper;
import com.pkb.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    
    @Autowired
    private CategoryMapper categoryMapper;
    
    @Override
    public List<Category> findAll() {
        return categoryMapper.findAll();
    }
    
    @Override
    public Category findById(Long id) {
        return categoryMapper.findById(id);
    }
    
    @Override
    public boolean save(Category category) {
        return categoryMapper.insert(category) > 0;
    }
    
    @Override
    public boolean update(Category category) {
        return categoryMapper.update(category) > 0;
    }
    
    @Override
    public boolean deleteById(Long id) {
        return categoryMapper.deleteById(id) > 0;
    }
}
