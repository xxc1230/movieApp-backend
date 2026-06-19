package com.softeem.moviesystemapi.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.softeem.moviesystemapi.entity.Movie;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MovieMapper extends BaseMapper<Movie> {
}