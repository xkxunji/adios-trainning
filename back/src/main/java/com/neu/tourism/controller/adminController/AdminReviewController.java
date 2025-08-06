package com.neu.tourism.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.Agency;
import com.neu.tourism.entity.Review;
import com.neu.tourism.entity.User;
import com.neu.tourism.service.ReviewService;
import com.neu.tourism.service.ScenicService;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.ReviewVO;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/review")
public class AdminReviewController {
    @Resource
    private ReviewService reviewService;
    @Resource
    private ScenicService scenicService;
    //查找所有景点
    @GetMapping("/getAllScenic")
    public R getAllScenic() {
        return R.success("查询所有景点成功",scenicService.list());
    }

    //查找景点的评论
    @GetMapping("/getReviewByScenicId/{scenicId}")
    public R getReviewByScenicId(@PathVariable Long scenicId) {
        List<ReviewVO> result = reviewService.findByScenicId(scenicId);
        if (result == null) {
            return R.error("没有评论数据");
        }

        return R.success("查询评论数据成功", result);
    }
    //根据评论id删除评论
    @DeleteMapping("/deleteByReviewId/{reviewId}")
    public R deleteByReviewId(@PathVariable Long reviewId) {
        boolean result = reviewService.removeById(reviewId);
        if (result) {
            return R.success("删除成功");
        }

        return R.error("删除失败");
    }
}
