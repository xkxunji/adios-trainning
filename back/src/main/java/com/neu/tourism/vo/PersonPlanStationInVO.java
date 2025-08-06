package com.neu.tourism.vo;

import lombok.Data;

import java.util.List;
@Data
public class PersonPlanStationInVO {
    private Long daySequence;
    private List<ScenicInVO> scenicVOList;
}
