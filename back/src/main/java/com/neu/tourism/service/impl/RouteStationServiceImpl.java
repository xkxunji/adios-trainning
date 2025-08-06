package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.Route;
import com.neu.tourism.entity.RouteStation;
import com.neu.tourism.mapper.RouteMapper;
import com.neu.tourism.mapper.RouteStationMapper;
import com.neu.tourism.service.RouteService;
import com.neu.tourism.service.RouteStationService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class RouteStationServiceImpl extends ServiceImpl<RouteStationMapper, RouteStation> implements RouteStationService {
    @Resource
    private RouteStationMapper routeStationMapper;
}
