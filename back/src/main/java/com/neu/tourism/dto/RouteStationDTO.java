package com.neu.tourism.dto;

import com.neu.tourism.entity.Scenic;
import lombok.Data;

import java.util.List;

@Data
public class RouteStationDTO {
    private Integer routeSequence;
    private List<Scenic> scenicVOList;
}
