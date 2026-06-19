package com.softeem.moviesystemadmin.module.movie.service.impl;

import com.softeem.moviesystemadmin.module.movie.entity.MovieCategory;
import com.softeem.moviesystemadmin.module.movie.mapper.MovieCategoryMapper;
import com.softeem.moviesystemadmin.module.movie.service.IMovieCategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 电影分类表 服务实现类
 */
@Service
public class MovieCategoryServiceImpl extends ServiceImpl<MovieCategoryMapper, MovieCategory> implements IMovieCategoryService {
}
