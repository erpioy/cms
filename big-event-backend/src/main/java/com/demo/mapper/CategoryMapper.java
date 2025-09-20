package com.demo.mapper;

import com.demo.pojo.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author erpi
 * @since 2025/8/31 19:59
 */

@Mapper
public interface CategoryMapper {
    // 新增文章分类
    @Insert("insert into category(category_name,category_alias,create_user,create_time,update_time)" +
            " values(#{categoryName},#{categoryAlias},#{createUser},#{createTime},#{updateTime})")
    void add(Category category);

    // 查询所有
    @Select("select * from category where create_user=#{userId}")
    List<Category> list(Integer userId);

    // 查询对应id下的文章
    @Select("select * from category where create_user=#{userId} and id=#{id}")
    Category findById(Integer userId, Integer id);

    // 更新文章分类
    /*@Update("update category set category_name=#{categoryName}, category_alias=#{categoryAlias} where id=#{id}")
    void update(Integer id, String categoryName, String categoryAlias);*/
    @Update("update category set category_name=#{categoryName}, category_alias=#{categoryAlias}, update_time = #{updateTime} where id=#{id}")
    void update(Category category);

    // 删除文章分类
    @Delete("delete from category where id=#{id}")
    void delete(Integer id);
}
