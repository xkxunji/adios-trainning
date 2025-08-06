package com.neu.tourism.controller;

import com.neu.tourism.entity.Review;
import com.neu.tourism.service.ReviewService;
import com.neu.tourism.utils.AliOssUtils;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.ReviewVO;
import com.neu.tourism.vo.RouteVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReviewController {
    @Resource
    private FileUploadController fileUploadController;
    @Resource
    private ReviewService reviewService;
    @GetMapping("/review/{scenicId}")
    public R findById(@PathVariable long scenicId) {
        List<ReviewVO> result = reviewService.findByScenicId(scenicId);
        if (result == null) {
            return R.error("没有评论数据");
        }

        return R.success("查询评论数据成功", result);
    }

    @PostMapping("/review/add")
    public R add(@RequestBody ReviewVO reviewVO){
        System.out.println(reviewVO.toString());
        Review review = new Review(reviewVO);
        if(reviewService.save(review)){
            return R.success("评论成功", review);
        }else{
            return R.error("评论失败");
        }
    }
}
