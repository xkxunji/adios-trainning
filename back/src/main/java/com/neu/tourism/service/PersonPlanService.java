package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.PersonPlan;
import com.neu.tourism.entity.RouteStation;
import com.neu.tourism.vo.PersonPlanVO;

import java.util.List;

public interface PersonPlanService extends IService<PersonPlan> {
    PersonPlanVO getPersonPlanByPlanId(Long planId);
}
