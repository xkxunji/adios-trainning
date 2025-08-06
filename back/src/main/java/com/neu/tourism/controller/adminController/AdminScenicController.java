package com.neu.tourism.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.neu.tourism.entity.Scenic;
import com.neu.tourism.mapper.ScenicMapper;
import com.neu.tourism.service.ScenicService;
import com.neu.tourism.utils.R;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/admin/scenic")
public class AdminScenicController {
    @Resource
    private ScenicService scenicService;

    @Resource
    private ScenicMapper scenicMapper;
    //根据景点id查询景点
    @GetMapping("/find/{scenicId}")
    public R getScenicById(@PathVariable long scenicId) {
        //构造条件查询器，构造查询景点id条件
        QueryWrapper<Scenic> wrapper = new QueryWrapper<>();
        wrapper.eq("id",scenicId);
        //getOne方法查询数据库
        Scenic result = scenicService.getOne(wrapper);

        if (result == null) {
            return R.error("景点不存在");
        }

        return R.success("景点查询成功", result);

    }
    //根据景点id修改景点
    @PatchMapping ("/update")
    public R updateScenic(@RequestBody Scenic scenic) {
        //构造条件查询器，构造查询景点id条件
        QueryWrapper<Scenic> wrapper = new QueryWrapper<>();
        wrapper.eq("id",scenic.getId());
        boolean result = scenicService.update(scenic, wrapper);
        if (result) {
            return R.success("修改景点成功");
        }
        return R.error("修改景点失败");
    }
    //添加景点，将查询到的最大id+1作为新添加景点的id
    @PostMapping ("/add")
    public R addScenic(@RequestBody Scenic scenic) {
        QueryWrapper<Scenic> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("MAX(id) as maxId");
        Map<String, Object> map = scenicMapper.selectMaps(queryWrapper).get(0);
        long maxId = (long) map.get("maxId");
        scenic.setId(maxId + 1);
        boolean result = scenicService.save(scenic);
        if (result) {
            return R.success("添加景点成功");
        }
        return R.error("添加景点失败");
    }
    //根据id删除景点
    @DeleteMapping ("/delete/{scenicId}")
    public R deleteScenic(@PathVariable Long scenicId) {
        //构造条件查询器，构造查询景点id条件
        QueryWrapper<Scenic> wrapper = new QueryWrapper<>();
        wrapper.eq("id",scenicId);
        boolean result = scenicService.remove(wrapper);

        if (result) {
            return R.success("删除景点成功");
        }

        return R.error("删除景点失败");

    }


}
