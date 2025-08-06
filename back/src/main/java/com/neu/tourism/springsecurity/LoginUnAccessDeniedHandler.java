package com.neu.tourism.springsecurity;

import cn.hutool.json.JSONUtil;
import com.neu.tourism.utils.R;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoginUnAccessDeniedHandler implements AccessDeniedHandler {
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json");
        R r = R.error("权限不足,请重新授权。");
        //将消息json化
        String json = JSONUtil.toJsonStr(r);
        //送到客户端
        response.getWriter().print(json);
    }
}