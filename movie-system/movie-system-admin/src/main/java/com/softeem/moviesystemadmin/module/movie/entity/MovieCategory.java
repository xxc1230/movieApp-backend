package com.softeem.moviesystemadmin.module.movie.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 电影分类表
 */
@Data
@TableName("movie_category")
public class MovieCategory implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String categoryName;
    private Integer sort;
    private Date createTime;
}
