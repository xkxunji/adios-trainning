package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.Route;
import com.neu.tourism.entity.User;
import com.neu.tourism.entity.UserVisitedRoutes;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserVisitedMapper extends BaseMapper<User> {
    List<Route> getUserVisitedRoutes(Long userId);

}
