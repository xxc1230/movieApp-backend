package com.softeem.moviesystemapi.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.softeem.moviesystemapi.Mapper.MovieMapper;
import com.softeem.moviesystemapi.entity.Movie;
import com.softeem.moviesystemapi.service.MovieService;
import org.springframework.stereotype.Service;

@Service
public class MovieServiceImpl extends ServiceImpl<MovieMapper, Movie>
        implements MovieService {
}
