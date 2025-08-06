package com.neu.tourism.vo;

import lombok.Data;

import java.util.List;
@Data
public class RouteStationInVO {
    private Integer routeSequence;
    private List<ScenicInVO> scenicVOList;
}
