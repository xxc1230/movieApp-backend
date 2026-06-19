package com.softeem.moviesystemadmin.module.movie.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 电影主表
 */
@Data
@TableName("movie")
public class Movie implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long categoryId;
    private String movieName;
    private String coverImg;
    private String actor;
    private String director;
    private String releaseDate;
    private String description;
    private String playUrl;
    private Integer playCount;
    private Date createTime;
}
