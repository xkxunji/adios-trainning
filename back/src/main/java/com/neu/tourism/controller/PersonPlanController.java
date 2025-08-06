package com.neu.tourism.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.*;
import com.neu.tourism.mapper.PersonPlanMapper;
import com.neu.tourism.mapper.PersonPlanStationMapper;
import com.neu.tourism.service.*;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.*;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/personPlan")
public class PersonPlanController {
     @Resource
     private PersonPlanService personPlanService;
     @Resource
    private ScenicService scenicService; // 注入

    @Resource
    private PersonPlanStationMapper planStationMapper; // 注入

    @Resource
    private PersonPlanMapper personPlanMapper; // 注入
    @Resource
    private PersonPlanStationService personPlanStationService;


     @GetMapping("/getById/{planId}")
     public R getPersonPlanByPlanId(@PathVariable Long planId) {
         PersonPlanVO PersonPlanVOList = personPlanService.getPersonPlanByPlanId(planId);
//         if(!PersonPlanVOList.isEmpty()){
//             return R.success("查询个人计划成功", PersonPlanVOList);
//         }else {
//             return R.error("查询个人计划失败");
//         }
         System.out.println("AAAAAA"+PersonPlanVOList);
         return R.success("查询个人计划成功", PersonPlanVOList);
     }




    @DeleteMapping("/delete/{personPlanId}")
    public R deletePersonPlan(@PathVariable Long personPlanId) {
        personPlanService.removeById(personPlanId);
        QueryWrapper<PersonPlanStation> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("planId", personPlanId);
        personPlanStationService.remove(queryWrapper);
        return R.success("删除计划成功");
    }

    @PostMapping("/add")
    public R addPersonPlan(@RequestBody PersonPlanInVO personPlanInVO) {

        List<PersonPlanStationInVO> personPlanStationInVO = personPlanInVO.getPersonPlanStationVOList();
        System.out.println(personPlanInVO);
        System.out.println("list size: " + personPlanStationInVO.size());
        PersonPlan p = new PersonPlan(
                personPlanInVO.getName(),
                personPlanInVO.getDescription(),
                personPlanInVO.getUserId()
        );
        if (personPlanMapper.insert(p)>0){
            Long newId = p.getPersonPlanId(); // 假设你的实体类 Route 中的 ID 字段名为 id
            System.out.println("新插入记录的 ID 是: " + newId);
        }
//        插入PLAN_STATION表
        for (PersonPlanStationInVO station : personPlanStationInVO){
            for(ScenicInVO scenic : station.getScenicVOList()){
                PersonPlanStation NewPersonPlanStation = new PersonPlanStation();
                NewPersonPlanStation.setPlanId(p.getPersonPlanId());
                NewPersonPlanStation.setDaySequence(station.getDaySequence());
                NewPersonPlanStation.setScenicId(scenic.getId());
                System.out.println(NewPersonPlanStation);
                personPlanStationService.save(NewPersonPlanStation);
            }
        }

        return R.success("添加成功");
    }


    @GetMapping("/finAllScenic")
    public R finAllScenic() {
        List<Scenic> allScenicList = scenicService.list();
        if (allScenicList != null) {
            return R.success("查询成功", allScenicList);
        }else {
            return R.error("查询失败");
        }

    }
    @GetMapping("/getPersonPlanListByUserId/{userId}")
    public R getPersonPlanListByUserId(@PathVariable Long userId) {
        QueryWrapper<PersonPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("userId", userId);
        List<PersonPlan> personPlanList = personPlanService.list(queryWrapper);
        List<PersonPlanVO> personPlanVOList = new ArrayList<>();
        System.out.println("personPlanList: " + personPlanList);
        for (PersonPlan personPlan : personPlanList) {
            personPlanVOList.add(personPlanService.getPersonPlanByPlanId(personPlan.getPersonPlanId()));
        }
        return R.success("路线查询成功", personPlanVOList);
    }

    @PatchMapping  ("/update")
    public R updatePersonPlan(@RequestBody PersonPlanInVO personPlanInVO) {
        System.out.println("personPlanInVO: " + personPlanInVO);
        long personPlanId = personPlanInVO.getPersonPlanId();
        System.out.println("personPlanId: " + personPlanId);
        List<PersonPlanStationInVO> personPlanStationInVO = personPlanInVO.getPersonPlanStationVOList();
        PersonPlan p = new PersonPlan(
                personPlanInVO.getPersonPlanId(),
                personPlanInVO.getName(),
                personPlanInVO.getDescription(),
                personPlanInVO.getUserId()
        );
        System.out.println(personPlanService.updateById(p));
        QueryWrapper<PersonPlanStation> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("planId", personPlanId);
        personPlanStationService.remove(queryWrapper);
//        插入ROUTE_STATION表
        for (PersonPlanStationInVO station : personPlanStationInVO){
            for(ScenicInVO scenic : station.getScenicVOList()){
                PersonPlanStation NewPersonPlanStation = new PersonPlanStation();
                NewPersonPlanStation.setPlanId(p.getPersonPlanId());
                NewPersonPlanStation.setDaySequence(station.getDaySequence());
                NewPersonPlanStation.setScenicId(scenic.getId());
                System.out.println(NewPersonPlanStation);
                personPlanStationService.save(NewPersonPlanStation);
            }
        }

        return R.success("保存成功");
    }
}
