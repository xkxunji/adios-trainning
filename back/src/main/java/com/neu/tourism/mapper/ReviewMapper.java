package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.Review;
import com.neu.tourism.entity.Route;
import com.neu.tourism.vo.ReviewVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReviewMapper extends BaseMapper<Review> {
    List<ReviewVO> findByScenicId(long scenicId);

}
