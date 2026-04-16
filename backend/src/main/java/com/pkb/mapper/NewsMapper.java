package com.pkb.mapper;

import com.pkb.entity.News;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface NewsMapper {
    
    @Select("SELECT * FROM news WHERE id = #{id}")
    News findById(Long id);
    
    @Select("SELECT * FROM news ORDER BY create_time DESC")
    List<News> findAll();
    
    @Select("SELECT * FROM news WHERE category = #{category} AND status = 1 ORDER BY create_time DESC")
    List<News> findByCategory(String category);
    
    @Select("<script>" +
            "SELECT * FROM news WHERE status = 1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%',#{keyword},'%') OR content LIKE CONCAT('%',#{keyword},'%')) " +
            "</if>" +
            "<if test='category != null and category != \"\"'>" +
            "AND category = #{category} " +
            "</if>" +
            "<if test='tag != null and tag != \"\"'>" +
            "AND tag = #{tag} " +
            "</if>" +
            "ORDER BY id DESC " +
            "</script>")
    List<News> search(@Param("keyword") String keyword, @Param("category") String category, @Param("tag") String tag);
    
    @Select("SELECT * FROM news WHERE status = 1 ORDER BY id DESC LIMIT #{offset}, #{pageSize}")
    List<News> findByPage(@Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    
    @Select("SELECT COUNT(*) FROM news WHERE status = 1")
    int countAll();
    
    @Select("<script>" +
            "SELECT * FROM news WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%',#{keyword},'%') OR content LIKE CONCAT('%',#{keyword},'%')) " +
            "</if>" +
            "ORDER BY create_time DESC " +
            "</script>")
    List<News> searchForAdmin(@Param("keyword") String keyword);
    
    @Insert("INSERT INTO news(title, content, category, tag, cover_image, video_url, author_id, author_name, view_count, status, create_time, update_time) " +
            "VALUES(#{title}, #{content}, #{category}, #{tag}, #{coverImage}, #{videoUrl}, #{authorId}, #{authorName}, 0, 1, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(News news);
    
    @Update("UPDATE news SET title = #{title}, content = #{content}, category = #{category}, tag = #{tag}, " +
            "cover_image = #{coverImage}, video_url = #{videoUrl}, update_time = NOW() WHERE id = #{id}")
    int update(News news);
    
    @Update("UPDATE news SET status = #{status}, update_time = NOW() WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    @Update("UPDATE news SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(Long id);
    
    @Delete("DELETE FROM news WHERE id = #{id}")
    int deleteById(Long id);
}
