package com.neu.tourism.controller;

import com.neu.tourism.entity.Route;
import com.neu.tourism.entity.UserVisitedRoutes;
import com.neu.tourism.entity.UserVisitedRoutesVO;
import com.neu.tourism.mapper.UserVisitedMapper;
import com.neu.tourism.mapper.UserVisitedRoutesMapper;
import com.neu.tourism.service.impl.RecommendationServiceImpl;
import com.neu.tourism.utils.R;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    @Resource
    private RecommendationServiceImpl recommendationServiceImpl;

    @Resource
    private UserVisitedRoutesMapper userVisitedRoutesMapper;

    @GetMapping("/{userId}")
    public R getRecommendations(@PathVariable Long userId) {
        //筛选用户相关度高的条路线,相关度降序
        //如果要限制条数加参数
        List<Route> result= recommendationServiceImpl.recommendRoutes(userId);
        if (result == null) {
            return R.error("没有推荐路线数据");
        }

        return R.success("查询所有路线数据成功", result);
    }

    @PostMapping("/addVisitRecord")
    public R addVisitRecord(@RequestBody UserVisitedRoutesVO userVisitedRoutesVO ) {
        UserVisitedRoutes userVisitedRoutes = new UserVisitedRoutes();
        userVisitedRoutes.setUserId(userVisitedRoutesVO.getUserId());
        userVisitedRoutes.setRouteId(userVisitedRoutesVO.getRouteId());
        System.out.println(userVisitedRoutes);
        int rows = userVisitedRoutesMapper.insert(userVisitedRoutes);
        if (rows > 0) {
            return R.success("访问记录添加成功");
        } else {
            return R.error("访问记录添加失败");
        }


    }
}