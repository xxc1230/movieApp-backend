package com.softeem.moviesystemapi.controller;

import com.softeem.moviesystemapi.utils.Result;
import com.softeem.moviesystemapi.entity.MovieCategory;
import com.softeem.moviesystemapi.service.CategoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Resource
    private CategoryService categoryService;

    // 查询全部分类
    @GetMapping("/list")
    public Result<List<MovieCategory>> getCategoryList(){
        List<MovieCategory> list = categoryService.list();
        return Result.success(list);
    }
}