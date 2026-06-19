package com.softeem.moviesystemapi.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.softeem.moviesystemapi.entity.Movie;
import com.softeem.moviesystemapi.service.MovieService;
import com.softeem.moviesystemapi.utils.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {
    @Resource
    private MovieService movieService;

    // 1.首页分页电影列表
    @GetMapping("/page/{pageNum}/{pageSize}")
    public Result<Page<Movie>> pageList(@PathVariable Long pageNum, @PathVariable Long pageSize){
        Page<Movie> page = new Page<>(pageNum,pageSize);
        Page<Movie> data = movieService.page(page);
        return Result.success(data);
    }

    // 2.根据分类ID筛选电影
    @GetMapping("/category/{cid}")
    public Result<List<Movie>> getByCid(@PathVariable Long cid){
        LambdaQueryWrapper<Movie> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Movie::getCategoryId,cid);
        List<Movie> list = movieService.list(wrapper);
        return Result.success(list);
    }

    // 3.电影详情
    @GetMapping("/detail/{id}")
    public Result<Movie> detail(@PathVariable Long id){
        Movie movie = movieService.getById(id);
        return Result.success(movie);
    }

    // 4.排行榜：播放量降序
    @GetMapping("/rank")
    public Result<List<Movie>> rankList(){
        LambdaQueryWrapper<Movie> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Movie::getPlayCount);
        List<Movie> list = movieService.list(wrapper);
        return Result.success(list);
    }

    // 5.点击播放，播放量+1
    @GetMapping("/play/addCount/{id}")
    public Result<String> addPlayCount(@PathVariable Long id){
        Movie movie = movieService.getById(id);
        movie.setPlayCount(movie.getPlayCount()+1);
        movieService.updateById(movie);
        return Result.success("播放量更新成功");
    }
}