package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.Credential;
import com.neu.tourism.entity.PersonPlan;
import com.neu.tourism.vo.PersonPlanVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PersonPlanMapper extends BaseMapper<PersonPlan> {

    PersonPlanVO getPersonPlanByPlanId(Long planId);
}
