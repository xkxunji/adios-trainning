package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.Route;
import com.neu.tourism.entity.User;
import com.neu.tourism.mapper.RouteMapper;
import com.neu.tourism.mapper.UserMapper;
import com.neu.tourism.mapper.UserVisitedMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationServiceImpl  {

    @Resource
    private RouteMapper routeMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserVisitedMapper userVisitedMapper;

    public List<Route> recommendRoutes(Long userId) {
        // 查询用户
        User user = userMapper.selectById(userId);

        // 查询所有route
        QueryWrapper<Route> queryWrapper = new QueryWrapper<>();
        List<Route> routeList = routeMapper.selectList(queryWrapper);

        // 获取用户访问历史
        List<Route> userVisitedRoutes = userVisitedMapper.getUserVisitedRoutes(userId);

        // 计算所有路线的相似度，包括已访问过的路线
        Map<Route, Double> routeSimilarities = new HashMap<>();
        for (Route route : routeList) {
            double similarity = calculateRouteSimilarity(userVisitedRoutes, route);
            routeSimilarities.put(route, similarity);
        }
        //输出Map查看路线和路线对应的相似度
        //System.out.println(routeSimilarities);
        //循环每个路线，计算相似度
        for (Map.Entry<Route, Double> entry : routeSimilarities.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        // 计算相似度后返回相似度较高的路线
        return routeSimilarities.entrySet().stream()
                .sorted(Map.Entry.<Route, Double>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // 计算两个路线的相似度
    private double calculateRouteSimilarity(List<Route> userRoutes, Route candidateRoute) {
        // 如果用户没有访问历史，返回0相似度
        if (userRoutes.isEmpty()) {
            return 0.0;
        }
//        计算候选路线与用户访问过的每个路线的相似度
//        取平均值作为最终相似度
        double similarity = 0.0;
        for (Route userRoute : userRoutes) {
            similarity += calculateTagSimilarity(userRoute, candidateRoute);
        }
        return similarity / userRoutes.size();
    }

    private double calculateTagSimilarity(Route route1, Route route2) {
        // 对于两个路线，提取其标签（tag1, tag2, tag3）
        // 使用 Jaccard 相似系数来计算标签集合的相似度
        // Jaccard 相似系数 = 交集大小 / 并集大小
        Set<String> tags1 = new HashSet<>(Arrays.asList(route1.getTag1(), route1.getTag2(), route1.getTag3()));
        Set<String> tags2 = new HashSet<>(Arrays.asList(route2.getTag1(), route2.getTag2(), route2.getTag3()));

        tags1.remove(null);
        tags2.remove(null);

        // 取交集
        Set<String> intersection = new HashSet<>(tags1);
        intersection.retainAll(tags2);

        // 取并集
        Set<String> union = new HashSet<>(tags1);
        union.addAll(tags2);

        // 交集/并集
        return union.isEmpty() ? 0.0 : (double) intersection.size() / union.size();
    }
}