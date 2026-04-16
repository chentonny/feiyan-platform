package com.pkb.service;

import com.pkb.entity.Category;
import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Long id);
    boolean save(Category category);
    boolean update(Category category);
    boolean deleteById(Long id);
}
