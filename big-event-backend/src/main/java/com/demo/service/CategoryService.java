package com.demo.service;

import com.demo.pojo.Category;

import java.util.List;

/**
 * @author erpi
 * @since 2025/8/31 19:58
 */
public interface CategoryService {

    // 新增分类
    void add(Category category);

    // 列表查询
    List<Category> list();

    // 根据文章分类id查询
    Category findById(Integer id);

    // 更新文章分类
    // void update(Integer id, String categoryName, String categoryAlias);
    void update(Category category);

    // 删除文章分类
    void delete(Integer id);
}
