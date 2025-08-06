package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.Route;
import com.neu.tourism.vo.RouteVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RouteMapper extends BaseMapper<Route> {
    List<Route> search(String searchContent);

    RouteVO findById(long id);

    List<Route> selectAll();
}
