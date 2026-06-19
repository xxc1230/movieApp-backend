package com.softeem.moviesystemadmin.module.movie.service.impl;

import com.softeem.moviesystemadmin.module.movie.entity.Movie;
import com.softeem.moviesystemadmin.module.movie.mapper.MovieMapper;
import com.softeem.moviesystemadmin.module.movie.service.IMovieService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 电影主表 服务实现类
 */
@Service
public class MovieServiceImpl extends ServiceImpl<MovieMapper, Movie> implements IMovieService {
}
