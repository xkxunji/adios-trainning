package com.neu.tourism.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;
@Data
public class PersonPlanInVO {
    private Long personPlanId;
    private String name;
    private String description;
    private Long userId;

    @JsonIgnoreProperties
    private List<PersonPlanStationInVO> personPlanStationVOList;
}
