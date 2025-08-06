package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.PersonPlan;
import com.neu.tourism.entity.PersonPlanStation;
import com.neu.tourism.mapper.PersonPlanMapper;
import com.neu.tourism.mapper.PersonPlanStationMapper;
import com.neu.tourism.service.PersonPlanService;
import com.neu.tourism.service.PersonPlanStationService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class PersonPlanStationServiceImpl extends ServiceImpl<PersonPlanStationMapper, PersonPlanStation> implements PersonPlanStationService  {
    @Resource
    private PersonPlanStationMapper personPlanStationMapper;
}
