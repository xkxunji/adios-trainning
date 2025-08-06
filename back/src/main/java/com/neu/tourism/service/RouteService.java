package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.Route;
import com.neu.tourism.vo.RouteVO;


import java.util.List;

public interface RouteService extends IService<Route>{

    List<Route> search(String searchContent);

    RouteVO findById(long id);

    List<Route> selectAll();
}


