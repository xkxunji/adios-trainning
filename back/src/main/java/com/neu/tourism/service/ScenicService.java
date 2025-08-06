package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.Scenic;

import java.util.List;

public interface ScenicService extends IService<Scenic> {
    List<Scenic> search(String searchContent);
}
