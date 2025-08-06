package com.neu.tourism.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neu.tourism.entity.Agency;
import com.neu.tourism.vo.AgencyVO;
import com.neu.tourism.service.AgencyService;
import com.neu.tourism.utils.R;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/agency")
public class AdminAgencyController {
    @Resource
    private AgencyService agencyService;
    //查询所有商家
    @GetMapping("/all")
    public R getAllAgencies() {
        return R.success("查询所有商家成功", agencyService.getAllAgencies());
    }
    //通过{name}查询指定姓名商家
    @GetMapping("/search/{name}")
    public R getAgencyByName(@PathVariable String name) {
        return R.success("查询商家成功", agencyService.getAgenciesByName(name));
    }
    //添加商家
    @PostMapping("/add")
    public R addAgency(@RequestBody AgencyVO agencyVO) {
         Agency agency = new Agency();
         agency.setName(agencyVO.getAgencyName());
         boolean result = agencyService.save(agency);
        if (result){
            return R.success("添加商家成功");
        }else {
            return R.error("添加商家失败");
        }
    }
    //根据商户id删除商家
    @DeleteMapping("/delete/{agencyId}")
    public R deleteAgency(@PathVariable Long agencyId) {
        QueryWrapper<Agency> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", agencyId);
        boolean result = agencyService.remove(queryWrapper);
        if (result){
            return R.success("删除商家成功");
        }else {
            return R.error("删除商家失败");
        }
    }
    //更新商家
    @PatchMapping("/update")
    public R updateAgency(@RequestBody AgencyVO agencyVO) {
        QueryWrapper<Agency> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", agencyVO.getAgencyId());
        Agency agency = new Agency();
        agency.setAgencyId(agencyVO.getAgencyId());
        agency.setName(agencyVO.getAgencyName());
        boolean result = agencyService.update(agency, queryWrapper);
        if (result){
            return R.success("更新商家成功");
        }else {
            return R.error("更新商家失败");
        }
    }

    //分页查询所有商家
    @GetMapping("/{pageNum}/{pageSize}")
    public R getAllAgenciesPage(@PathVariable Integer pageNum, @PathVariable Integer pageSize) {
        Page<AgencyVO> result = agencyService.getAllAgenciesPage(pageNum, pageSize);
        return R.success("查询所有商家成功", result);
    }
    //分页查询指定商家
    @GetMapping("/search/{pageNum}/{pageSize}/{name}")
    public R getAgencyByNamePage(@PathVariable Integer pageNum, @PathVariable Integer pageSize, @PathVariable String name) {
        Page<AgencyVO> result = agencyService.getAgenciesByNamePage(pageNum, pageSize, name);
        return R.success("查询商家成功", result);
    }
}
