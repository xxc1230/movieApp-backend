package com.softeem.moviesystemadmin.module.movie.mapper;

import com.softeem.moviesystemadmin.module.movie.entity.MovieCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 电影分类表 Mapper
 */
@Mapper
public interface MovieCategoryMapper extends BaseMapper<MovieCategory> {
}
