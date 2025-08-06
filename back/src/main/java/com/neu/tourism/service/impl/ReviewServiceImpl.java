package com.neu.tourism.service.impl;

import com.neu.tourism.entity.Review;
import com.neu.tourism.entity.Route;
import com.neu.tourism.mapper.ReviewMapper;
import com.neu.tourism.mapper.RouteMapper;
import com.neu.tourism.service.ReviewService;
import com.neu.tourism.service.RouteService;
import com.neu.tourism.vo.ReviewVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

@Service
public class ReviewServiceImpl extends ServiceImpl<ReviewMapper, Review> implements ReviewService {

    @Resource
    private ReviewMapper reviewMapper;

    @Override
    public List<ReviewVO> findByScenicId(long scenicId) {
        return reviewMapper.findByScenicId(scenicId);
    }
}
