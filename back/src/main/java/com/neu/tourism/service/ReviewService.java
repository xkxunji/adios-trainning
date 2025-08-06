package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.Review;
import com.neu.tourism.entity.Route;
import com.neu.tourism.vo.ReviewVO;
import com.neu.tourism.vo.RouteVO;

import java.util.List;

public interface ReviewService extends IService<Review> {
    List<ReviewVO> findByScenicId(long scenicId);
}
