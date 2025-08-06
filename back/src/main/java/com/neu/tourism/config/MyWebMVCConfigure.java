package com.neu.tourism.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MyWebMVCConfigure implements WebMvcConfigurer {
//
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//
//        registry.addMapping("/**")
//                //允许通过的路径，不一定要写对应的517x端口，所以可以写*
//                .allowedOrigins("http://localhost:5173")
////                .allowedOrigins("*")
////                .allowedOrigins("http://localhost:80")
//                .allowCredentials(true)
//                .allowedMethods("GET", "POST", "DELETE", "PUT", "PATCH")
//                .allowedHeaders("*")
//                .maxAge(36000);
//    }
}