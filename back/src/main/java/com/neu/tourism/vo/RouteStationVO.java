package com.neu.tourism.vo;

import com.neu.tourism.entity.Scenic;
import lombok.Data;

import java.util.List;

@Data
public class RouteStationVO {
    private Integer routeSequence;
    private List<ScenicVO> scenicVOList;
}
