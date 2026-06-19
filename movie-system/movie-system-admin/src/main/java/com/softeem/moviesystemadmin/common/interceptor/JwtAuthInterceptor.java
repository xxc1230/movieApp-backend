package com.softeem.moviesystemadmin.common.interceptor;

import com.softeem.moviesystemadmin.common.constant.AuthConstant;
import com.softeem.moviesystemadmin.common.constant.ResultCodeEnum;
import com.softeem.moviesystemadmin.common.exception.BusinessException;
import com.softeem.moviesystemadmin.common.util.JwtUtil;
import com.softeem.moviesystemadmin.common.util.LoginUserUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtAuthInterceptor implements HandlerInterceptor {
    private final JwtUtil jwtUtil;

    public JwtAuthInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String header = request.getHeader(AuthConstant.TOKEN_HEADER);
        if (header == null || !header.startsWith(AuthConstant.TOKEN_PREFIX)) {
            throw new BusinessException(ResultCodeEnum.UNAUTHORIZED.getCode(), "请先登录");
        }
        String token = header.replace(AuthConstant.TOKEN_PREFIX, "");
        if (jwtUtil.isExpire(token)) {
            throw new BusinessException(ResultCodeEnum.UNAUTHORIZED.getCode(), "token已过期");
        }
        Long userId = jwtUtil.getUserId(token);
        LoginUserUtil.setUserId(userId);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        LoginUserUtil.remove();
    }
}