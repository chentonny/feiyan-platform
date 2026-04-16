package com.pkb.service;

import com.pkb.entity.Tag;
import java.util.List;

public interface TagService {
    List<Tag> findAll();
    Tag findById(Long id);
    boolean save(Tag tag);
    boolean update(Tag tag);
    boolean deleteById(Long id);
}
