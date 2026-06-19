package com.softeem.moviesystemapi.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("movie")
public class Movie {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long categoryId;
    private String movieName;
    private String coverImg;
    private String actor;
    private String director;
    private String releaseDate;
    private String description;
    private String playUrl; // m3u8地址
    private Integer playCount;
    private LocalDateTime createTime;
}