package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.Route;

import com.neu.tourism.mapper.RouteMapper;

import com.neu.tourism.service.RouteService;

import com.neu.tourism.vo.RouteVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteServiceImpl extends ServiceImpl<RouteMapper, Route> implements RouteService {

    @Resource
    private RouteMapper routeMapper;

    @Override
    public List<Route> search(String searchContent) {
        return routeMapper.search(searchContent);
    }

    @Override
    public RouteVO findById(long id) {
        return routeMapper.findById(id);
    }

    @Override
    public List<Route> selectAll() {
        return routeMapper.selectAll();
    }
}
