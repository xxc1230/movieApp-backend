package com.softeem.moviesystemadmin.module.movie.controller;

import com.softeem.moviesystemadmin.module.movie.entity.Movie;
import com.softeem.moviesystemadmin.module.movie.service.IMovieService;
import com.softeem.moviesystemadmin.common.result.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 电影主表 前端控制器
 */
@RestController
@RequestMapping("/movie/movie")
public class MovieController {

    @Autowired
    private IMovieService service;

    @GetMapping("/page")
    public Result<Page<Movie>> page(@RequestParam(defaultValue = "1") Integer current,
                                    @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(service.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<List<Movie>> list() {
        return Result.success(service.list());
    }

    @GetMapping("/{id}")
    public Result<Movie> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Movie entity) {
        return Result.success(service.save(entity));
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Movie entity) {
        return Result.success(service.updateById(entity));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(service.removeById(id));
    }
}
