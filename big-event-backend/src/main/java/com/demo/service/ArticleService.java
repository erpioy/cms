package com.demo.service;

import com.demo.pojo.Article;
import com.demo.pojo.PageBean;

/**
 * @author erpi
 * @since 2025/9/2 20:15
 */
public interface ArticleService {
    // 添加文章
    void add(Article article);

    // 分页查询
    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    // 根据id，查询文章详情
    Article findById(Integer id);

    // 更新文章
    void update(Article article);

    // 删除文章
    void delete(Integer id);
}
