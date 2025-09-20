package com.demo.mapper;

import com.demo.pojo.Article;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author erpi
 * @since 2025/9/2 20:15
 */

@Mapper
public interface ArticleMapper {

    // 添加文章
    @Insert("insert into article(title,content,cover_img,state,category_id," +
            "create_user,create_time,update_time) " +
            "values(#{title},#{content},#{coverImg},#{state},#{categoryId},#{createUser},#{createTime},#{updateTime})")
    void add(Article article);

    // 分页查询
    List<Article> list(Integer userId, Integer categoryId, String state);

    // 获取文章详情
    @Select("select * from article where id=#{id}")
    Article findById(Integer id);

    // 更新文章
    @Update("update article set title=#{title},content=#{content},article.cover_img=#{coverImg},state=#{state},category_id=#{categoryId},update_time=#{updateTime}" +
            " where id=#{id}")
    void update(Article article);

    // 删除文章
    @Delete("delete from article where id=#{id}")
    void delete(Integer id);
}
