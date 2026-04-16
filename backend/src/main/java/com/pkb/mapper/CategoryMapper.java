package com.pkb.mapper;

import com.pkb.entity.Category;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CategoryMapper {
    
    @Select("SELECT * FROM category ORDER BY create_time DESC")
    List<Category> findAll();
    
    @Select("SELECT * FROM category WHERE id = #{id}")
    Category findById(Long id);
    
    @Select("SELECT * FROM category WHERE name = #{name}")
    Category findByName(String name);
    
    @Insert("INSERT INTO category(name, create_time) VALUES(#{name}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);
    
    @Update("UPDATE category SET name = #{name} WHERE id = #{id}")
    int update(Category category);
    
    @Delete("DELETE FROM category WHERE id = #{id}")
    int deleteById(Long id);
}
