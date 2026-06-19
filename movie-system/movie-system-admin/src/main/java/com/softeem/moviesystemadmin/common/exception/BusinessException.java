package com.softeem.moviesystemadmin.common.exception;

import com.softeem.moviesystemadmin.common.constant.ResultCodeEnum;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private Integer code;

    public BusinessException(String msg) {
        super(msg);
        this.code = ResultCodeEnum.FAIL.getCode();
    }

    public BusinessException(Integer code, String msg) {
        super(msg);
        this.code = code;
    }
}