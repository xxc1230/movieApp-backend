package com.softeem.moviesystemadmin.common.result;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;

import java.util.List;

@Data
public class PageResp<T> {
    private List<T> records;
    private Long total;
    private Long current;
    private Long size;

    public static <T> PageResp<T> convert(IPage<T> page) {
        PageResp<T> resp = new PageResp<>();
        resp.setRecords(page.getRecords());
        resp.setTotal(page.getTotal());
        resp.setCurrent(page.getCurrent());
        resp.setSize(page.getSize());
        return resp;
    }
}