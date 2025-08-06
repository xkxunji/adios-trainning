package com.neu.tourism.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class PersonPlanVO {
    private Long personPlanId;
    private String name;
    private String description;
    private Long userId;

 @JsonIgnoreProperties
    private List<PersonPlanStationVO> personPlanStationVOList;
}
