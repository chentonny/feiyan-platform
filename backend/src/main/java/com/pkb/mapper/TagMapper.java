package com.pkb.mapper;

import com.pkb.entity.Tag;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface TagMapper {
    
    @Select("SELECT * FROM tag ORDER BY create_time DESC")
    List<Tag> findAll();
    
    @Select("SELECT * FROM tag WHERE id = #{id}")
    Tag findById(Long id);
    
    @Select("SELECT * FROM tag WHERE name = #{name}")
    Tag findByName(String name);
    
    @Insert("INSERT INTO tag(name, create_time) VALUES(#{name}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Tag tag);
    
    @Update("UPDATE tag SET name = #{name} WHERE id = #{id}")
    int update(Tag tag);
    
    @Delete("DELETE FROM tag WHERE id = #{id}")
    int deleteById(Long id);
}
