package com.demo.controller;

import com.demo.pojo.Category;
import com.demo.pojo.Result;
import com.demo.service.CategoryService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author erpi
 * @since 2025/8/31 19:58
 */

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Result add(@RequestBody @Validated(Category.Add.class) Category category){
        categoryService.add(category);
        return Result.success();
    }

    @GetMapping
    public Result<List<Category>> list(){
        List<Category> cs = categoryService.list();
        return Result.success(cs);
    }

    // 根据文章分类id进行查询，只能查询到当前登录用户创建的文章分类
    @GetMapping("/detail")  // 直接用Integer来接收，会自动实现类型转换
    public Result<Category> detail(@RequestParam Integer id, HttpServletResponse response){
        Category category = (categoryService.findById(id));
        if (category==null){
            response.setStatus(404);
            return Result.error("资源不存在：未找到对应分类");
        }
        return Result.success(category);
    }

    // 更新文章分类
    /*@PutMapping
    public Result update(@RequestBody Map<String,Object> map, HttpServletResponse response){
        Integer id = (Integer) map.get("id");
        String categoryName = (String) map.get("categoryName");
        String categoryAlias = (String) map.get("categoryAlias");
        *//*Category aCategory = (categoryService.findById(id));
        if (aCategory==null){
            response.setStatus(404);
            return Result.error("资源不存在：未找到对应分类");
        }*//*
        categoryService.update(id,categoryName,categoryAlias);
        return Result.success();
    }*/
    @PutMapping
    public Result update(@RequestBody @Validated(Category.Update.class) Category category){
        categoryService.update(category);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam Integer id){
        categoryService.delete(id);
        return Result.success();
    }
}
