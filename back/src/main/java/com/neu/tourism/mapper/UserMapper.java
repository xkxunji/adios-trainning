package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
//    void login(User user);
      User getUserByName(String userName);
}
