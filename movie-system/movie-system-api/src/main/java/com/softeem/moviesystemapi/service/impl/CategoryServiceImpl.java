package com.softeem.moviesystemapi.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.softeem.moviesystemapi.Mapper.MovieCategoryMapper;
import com.softeem.moviesystemapi.entity.MovieCategory;
import com.softeem.moviesystemapi.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends ServiceImpl<MovieCategoryMapper, MovieCategory>
        implements CategoryService {
}