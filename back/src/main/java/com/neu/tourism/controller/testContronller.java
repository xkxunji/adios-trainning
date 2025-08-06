package com.neu.tourism.controller;

import com.neu.tourism.utils.R;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class testContronller {
    //匿名访问测试
    @GetMapping(value = "/test1")
    public R test1(){
        System.out.println("test3...");
        return R.success("test3...");
    }

    //登录访问测试
    @GetMapping(value = "/test2")
    public R test2(){
        System.out.println("test3...");
        return R.success("test3...");
    }

    /**
     * 测试方法3 -- 登录后，具有admin角色才能访问
     */
    @PreAuthorize(value = "hasRole('admin')")
    @GetMapping(value = "/test3")
    public R test3(){
        System.out.println("test3...");
        return R.success("test3...");
    }

    /**
     * 测试方法4 -- 登录后，具有admin或者CEO角色才能访问
     */
    @PreAuthorize(value = "hasAnyRole('admin','CEO')")
    @GetMapping(value = "/test4")
    public R test4(){
        System.out.println("test4...");
        return R.success("test4...");
    }

    /**
     * 测试方法5 -- 登录后，同时具有CTO和CFO角色才能访问
     */
    @PreAuthorize(value = "hasRole('CTO') and hasRole('CEO')")
    @GetMapping(value = "/test5")
    public R test5(){
        System.out.println("test5...");
        return R.success("test5...");
    }
    /**
     * 测试方法6 -- 登录后，具有 user:add权限可以访问
     */
    @PreAuthorize(value = "hasAuthority('user:add')")
    @GetMapping(value = "/test6")
    public R test6(){
        System.out.println("test6...");
        return R.success("test6...");
    }

    /**
     * 测试方法7 -- 登录后，具有 user:add 或者 user:del权限可以访问
     */
    @PreAuthorize(value = "hasAnyAuthority('user:add','user:del')")
    @GetMapping(value = "/test7")
    public R test7(){
        System.out.println("test7...");
        return R.success("test7...");
    }

    /**
     * 测试方法8 -- 登录后，具有 user:add 和 user:del权限可以访问
     */
    @PreAuthorize(value = "hasAuthority('user:add') and hasAuthority('user:del')")
    @GetMapping(value = "/test8")
    public R test8(){
        System.out.println("test8...");
        return R.success("test8...");
    }
}
