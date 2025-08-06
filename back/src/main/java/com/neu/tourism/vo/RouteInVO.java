package com.neu.tourism.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
@Data
public class RouteInVO {
    private Long id;
    private String routeName;
    private int price;
    private String tag1;
    private String tag2;
    private String tag3;
    private LocalDate startTime;

    private LocalDate endTime;
    private String imageUrl;
    private String descriptions;
    private Long agencyId;
    private String agencyName;
    @JsonIgnoreProperties
    private List<RouteStationInVO> stationVOList;
}

