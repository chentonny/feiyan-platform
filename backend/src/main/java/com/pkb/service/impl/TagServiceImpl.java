package com.pkb.service.impl;

import com.pkb.entity.Tag;
import com.pkb.mapper.TagMapper;
import com.pkb.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TagServiceImpl implements TagService {
    
    @Autowired
    private TagMapper tagMapper;
    
    @Override
    public List<Tag> findAll() {
        return tagMapper.findAll();
    }
    
    @Override
    public Tag findById(Long id) {
        return tagMapper.findById(id);
    }
    
    @Override
    public boolean save(Tag tag) {
        return tagMapper.insert(tag) > 0;
    }
    
    @Override
    public boolean update(Tag tag) {
        return tagMapper.update(tag) > 0;
    }
    
    @Override
    public boolean deleteById(Long id) {
        return tagMapper.deleteById(id) > 0;
    }
}
