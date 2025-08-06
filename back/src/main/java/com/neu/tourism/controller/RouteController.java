package com.neu.tourism.controller;

import com.neu.tourism.entity.Route;
import com.neu.tourism.entity.UserVisitedRoutes;
import com.neu.tourism.entity.UserVisitedRoutesVO;
import com.neu.tourism.service.RouteService;
import com.neu.tourism.service.impl.RecommendationServiceImpl;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.RouteVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/route")
public class RouteController {
    @Resource
    private RouteService routeService;
    @Resource
    private RecommendationServiceImpl recommendationServiceImpl;

    @GetMapping("")
    public R getRouteAll() {
        //mybatis持久化接口list返回所有
        List<Route> result = routeService.list();
//        System.out.println(result);
        if (result == null) {
            return R.error("没有路线数据");
        }

        return R.success("查询所有路线数据成功", result);

    }


    /**
     * 根据id查询路线
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R findById(@PathVariable long id) {
        RouteVO routeVO = routeService.findById(id);
        return R.success("路线查询成功", routeVO);
    }

    @GetMapping("/search/{searchContent}")
    public R getRouteBySearchContent(@PathVariable String searchContent) {

        List<Route> result = routeService.search(searchContent);

        if (result == null) {
            return R.error("路线不存在");
        }
        System.out.println(result);
        return R.success("路线查询成功", result);


    }



}
