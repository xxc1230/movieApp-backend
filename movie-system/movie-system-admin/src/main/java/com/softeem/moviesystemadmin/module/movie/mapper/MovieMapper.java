package com.softeem.moviesystemadmin.module.movie.mapper;

import com.softeem.moviesystemadmin.module.movie.entity.Movie;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 电影主表 Mapper
 */
@Mapper
public interface MovieMapper extends BaseMapper<Movie> {
}
