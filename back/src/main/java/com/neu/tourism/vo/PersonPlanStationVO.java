package com.neu.tourism.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data
public class PersonPlanStationVO {
    private Long daySequence;
    private List<ScenicVO> scenicVOList;
}
