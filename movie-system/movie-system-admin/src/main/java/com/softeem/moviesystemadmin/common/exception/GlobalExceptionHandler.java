package com.softeem.moviesystemadmin.common.exception;

import com.softeem.moviesystemadmin.common.result.R;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseBody
    @ExceptionHandler(BusinessException.class)
    public R<?> businessException(BusinessException e) {
        return R.fail(e.getCode(), e.getMessage());
    }

    @ResponseBody
    @ExceptionHandler(Exception.class)
    public R<?> allException(Exception e) {
        e.printStackTrace();
        return R.fail("服务器异常：" + e.getMessage());
    }
}