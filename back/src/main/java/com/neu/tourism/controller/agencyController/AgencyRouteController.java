package com.neu.tourism.controller.agencyController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.RouteStation;
import com.neu.tourism.entity.Route;
import com.neu.tourism.entity.Scenic;
import com.neu.tourism.mapper.RouteMapper;
import com.neu.tourism.service.RouteService;
import com.neu.tourism.service.RouteStationService;
import com.neu.tourism.service.ScenicService;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.RouteInVO;
import com.neu.tourism.vo.RouteStationInVO;
import com.neu.tourism.vo.RouteVO;
import com.neu.tourism.vo.ScenicInVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping ("/agency/route")
public class AgencyRouteController {

    @Resource
    private RouteStationService routeStationService;
    @Resource
    private RouteService routeService;
    @Resource
    private ScenicService scenicService; // 注入
    @Resource
    private RouteMapper routeMapper; // 注入

    @DeleteMapping("/delete/{routeId}")
    public R deleteRoute(@PathVariable Long routeId) {
        routeService.removeById(routeId);
        QueryWrapper<RouteStation> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("routeId", routeId);
        routeStationService.remove(queryWrapper);
        return R.success("删除路线成功");
    }

    @PostMapping("/add")
    public R addRoute(@RequestBody RouteInVO routeInVO) {
        List<RouteStationInVO> routeStationInVO = routeInVO.getStationVOList();
        System.out.println("list size: " + routeStationInVO.size());
        Route r = new Route(
                routeInVO.getRouteName(),
                routeInVO.getPrice(),
                routeInVO.getTag1(),
                routeInVO.getTag2(),
                routeInVO.getTag3(),
                routeInVO.getDescriptions(),
                routeInVO.getStartTime().atStartOfDay(),
                routeInVO.getEndTime().atStartOfDay(),
                routeInVO.getImageUrl(),
                routeInVO.getAgencyId()
                );
        if (routeMapper.insert(r)>0){
            Long newId = r.getId();
            System.out.println("新插入记录的 ID 是: " + newId);
        }
        //插入ROUTE_STATION表
        for (RouteStationInVO station : routeStationInVO){
            for(ScenicInVO scenic : station.getScenicVOList()){
                RouteStation newRouteStation = new RouteStation();
                newRouteStation.setRouteId(r.getId());
                newRouteStation.setRouteSequence(station.getRouteSequence());
                newRouteStation.setScenicId(scenic.getId());
                System.out.println(newRouteStation);
                routeStationService.save(newRouteStation);
            }
        }

        return R.success("添加成功");
    }


    @GetMapping("/finAllScenic")
    public R finAllScenic() {
        List<Scenic> allScenicList = scenicService.list();
        if (allScenicList != null) {
            return R.success("查询成功", allScenicList);
        }else {
            return R.error("查询失败");
        }

    }
    @GetMapping("/getRouteListByAgencyId/{agencyId}")
    public R getRouteListByAgencyId(@PathVariable Long agencyId) {
        QueryWrapper<Route> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("id").eq("agencyId", agencyId);
        List<Route> routeList = routeService.list(queryWrapper);
        List<RouteVO> routeVOList = new ArrayList<>();
        System.out.println("routeList: " + routeList);
        for (Route route : routeList) {
            routeVOList.add(routeService.findById(route.getId()));
        }
//        RouteVO routeVO = routeService.findById(routeId);
//        return R.success("路线查询成功", routeVO);
        return R.success("路线查询成功", routeVOList);
    }

    @PatchMapping  ("/update")
    public R updateRoute(@RequestBody RouteInVO routeInVO) {
        System.out.println(routeInVO);
        long routeId = routeInVO.getId();
        System.out.println("routeId: " + routeId);
        List<RouteStationInVO> routeStationInVO = routeInVO.getStationVOList();
        Route r = new Route(
                routeInVO.getRouteName(),
                routeInVO.getPrice(),
                routeInVO.getTag1(),
                routeInVO.getTag2(),
                routeInVO.getTag3(),
                routeInVO.getDescriptions(),
                routeInVO.getStartTime().atStartOfDay(),
                routeInVO.getEndTime().atStartOfDay(),
                routeInVO.getImageUrl(),
                routeInVO.getAgencyId()
        );
        r.setId(routeId);
        routeService.updateById(r);
        QueryWrapper<RouteStation> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("routeId", routeId);
        routeStationService.remove(queryWrapper);
        //插入ROUTE_STATION表
        for (RouteStationInVO station : routeStationInVO){
            for(ScenicInVO scenic : station.getScenicVOList()){
                RouteStation newRouteStation = new RouteStation();
                newRouteStation.setRouteId(routeId);
                newRouteStation.setRouteSequence(station.getRouteSequence());
                newRouteStation.setScenicId(scenic.getId());
                System.out.println(newRouteStation);
                routeStationService.save(newRouteStation);
            }
        }
        return R.success("保存成功");
    }
}

