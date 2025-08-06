package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.Credential;
import com.neu.tourism.entity.PersonPlan;
import com.neu.tourism.mapper.CredentialMapper;
import com.neu.tourism.mapper.PersonPlanMapper;
import com.neu.tourism.service.CredentialService;
import com.neu.tourism.service.PersonPlanService;
import com.neu.tourism.vo.PersonPlanVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonPlanServiceImpl extends ServiceImpl<PersonPlanMapper, PersonPlan> implements PersonPlanService {
    @Resource
    private PersonPlanMapper personPlanMapper;


    @Override
    public PersonPlanVO getPersonPlanByPlanId(Long planId) {
        return personPlanMapper.getPersonPlanByPlanId(planId);
    }
}
