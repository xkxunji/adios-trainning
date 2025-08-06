package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.User;

public interface UserService extends IService<User> {

    public void login(User user);
}
