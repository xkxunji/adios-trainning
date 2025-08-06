package com.neu.tourism.config;

import com.neu.tourism.springsecurity.JwtAuthenticationTokenFilter;
import com.neu.tourism.springsecurity.LoginUnAccessDeniedHandler;
import com.neu.tourism.springsecurity.LoginUnAuthenticationEntryPointHandler;
import com.neu.tourism.springsecurity.LogoutStatusSuccessHandler;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.AuthorizeHttpRequestsDsl;
import org.springframework.security.config.annotation.web.AuthorizeRequestsDsl;
import org.springframework.security.config.annotation.web.SessionManagementDsl;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
@EnableWebSecurity
public class SecurityConfig {
    @Resource
    LoginUnAuthenticationEntryPointHandler loginUnAuthenticationEntryPointHandler;
    @Resource
    private JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;
    @Resource
    private LoginUnAccessDeniedHandler loginUnAccessDeniedHandler;
    @Resource
    private LogoutStatusSuccessHandler logoutStatusSuccessHandler;
    @Resource
    private CorsFilter corsFilter;

    @Bean
    public PasswordEncoder generalPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        //防止跨站请求伪造
        http.csrf(csrf->csrf.disable());
        //关闭session会话
        http.sessionManagement(SessionManagement->{SessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS);});
        //允许匿名访问
        http.authorizeHttpRequests(authorizeRequests->{authorizeRequests.requestMatchers("/api/logout","/ws","/app/**", "/topic/**", "/queue/**", "/ws/**", "/chat/**","/chat","/alipay/**","/user/login","/test1","/user/register").permitAll().requestMatchers(HttpMethod.OPTIONS, "/**").permitAll().anyRequest().authenticated();});
        //自定义过滤器，先于所有过滤器执行
        http.addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);
        //异常访问处理，通常是用户访问未授权资源时触发
        http.exceptionHandling(exceptionHandling->{exceptionHandling.authenticationEntryPoint(loginUnAuthenticationEntryPointHandler);});
        http.exceptionHandling(exceptionHandling->{exceptionHandling.accessDeniedHandler(loginUnAccessDeniedHandler);});
        http.logout(logout->{logout.logoutUrl("/api/logout").logoutSuccessHandler(logoutStatusSuccessHandler);});
        return http.build();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
    }
