package com.neu.tourism.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    @Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许前端源（保持不变）
        config.addAllowedOriginPattern("http://localhost:5173"); // 支持带端口的本地域名
        config.addAllowedOriginPattern("http://localhost");
        // 显式允许OPTIONS方法（增强兼容性）
        config.addAllowedMethod("*");
        config.addAllowedMethod(HttpMethod.OPTIONS);
        config.addAllowedMethod(HttpMethod.GET);
        config.addAllowedMethod(HttpMethod.POST);
        config.addAllowedMethod(HttpMethod.PUT);
        config.addAllowedMethod(HttpMethod.DELETE);
        config.addAllowedMethod(HttpMethod.PATCH);
        // 允许所有请求头（包括自定义头如Token）
        config.addAllowedHeader("*");
        // 允许携带Cookie（如果前端需要）
        config.setAllowCredentials(true);
        // 预检请求有效期（3600秒=1小时，减少重复预检）
        config.setMaxAge(3600L);

        // 对所有接口生效
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}