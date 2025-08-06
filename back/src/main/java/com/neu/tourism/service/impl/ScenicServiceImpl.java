package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.Scenic;
import com.neu.tourism.mapper.ScenicMapper;
import com.neu.tourism.service.ScenicService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScenicServiceImpl extends ServiceImpl<ScenicMapper, Scenic> implements ScenicService {

    @Resource
    private ScenicMapper scenicMapper;

    @Override
    public List<Scenic> search(String searchContent) {
        return scenicMapper.search(searchContent);
    }
}
