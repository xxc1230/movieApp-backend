package com.softeem.moviesystemapi.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("movie_category")
public class MovieCategory {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String categoryName;
    private Integer sort;
    private LocalDateTime createTime;
}