package com.softeem.moviesystemadmin.module.movie.controller;

import com.softeem.moviesystemadmin.module.movie.entity.MovieCategory;
import com.softeem.moviesystemadmin.module.movie.service.IMovieCategoryService;
import com.softeem.moviesystemadmin.common.result.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 电影分类表 前端控制器
 */
@RestController
@RequestMapping("/movie/movieCategory")
public class MovieCategoryController {

    @Autowired
    private IMovieCategoryService service;

    @GetMapping("/page")
    public Result<Page<MovieCategory>> page(@RequestParam(defaultValue = "1") Integer current,
                                            @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(service.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<List<MovieCategory>> list() {
        return Result.success(service.list());
    }

    @GetMapping("/{id}")
    public Result<MovieCategory> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody MovieCategory entity) {
        return Result.success(service.save(entity));
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody MovieCategory entity) {
        return Result.success(service.updateById(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }
}
