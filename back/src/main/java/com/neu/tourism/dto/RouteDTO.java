package com.neu.tourism.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.neu.tourism.entity.Scenic;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class RouteDTO {
    private Long id;
    private String routeName;
    private int price;
    private String tag1;
    private String tag2;
    private String tag3;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate startTime;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate endTime;
    private String imageUrl;
    private String descriptions;
    @JsonIgnoreProperties
    private List<RouteStationDTO> stationVOList;
}
