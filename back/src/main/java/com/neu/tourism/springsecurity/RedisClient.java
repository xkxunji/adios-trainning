package com.neu.tourism.springsecurity;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Component
public class RedisClient {
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public void set (String key,String value){
        stringRedisTemplate.opsForValue().set(key,value);
    }

    public void set (String key,String value,Long time){
        stringRedisTemplate.opsForValue().set(key,value,time, TimeUnit.MILLISECONDS);
    }

    public String get(String key){
        return stringRedisTemplate.opsForValue().get(key);
    }

    public void del(String key){
        stringRedisTemplate.delete(key);
    }


    public Boolean exists(String key){
        return stringRedisTemplate.hasKey(key);
    }


}
