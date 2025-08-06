package com.neu.tourism;

import com.neu.tourism.controller.RouteController;
import com.neu.tourism.entity.Route;
import com.neu.tourism.mapper.RouteMapper;
import com.neu.tourism.service.RouteService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;


@SpringBootTest
@ActiveProfiles("test")
class BackApplicationTests {

    @Autowired
    private PasswordEncoder passwordEncoder;



    @Test
    void test(){
        String encode = passwordEncoder.encode("123456");
        System.out.println(encode);
    }
}
