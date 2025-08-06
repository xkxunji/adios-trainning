package com.neu.tourism.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.Scenic;
import com.neu.tourism.service.ScenicService;
import com.neu.tourism.utils.R;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
public class ScenicController {
    @Resource
    private ScenicService scenicService;


    @GetMapping("/index")
    public R getScenicAll() {
        //mybatis持久化接口list返回所有
        List<Scenic> result = scenicService.list();
//        System.out.println(result);
        if (result == null) {
            return R.error("没有景点数据");
        }

        return R.success("查询所有景点成功", result);

    }

    @GetMapping("/scenic/{scenicId}")
    public R getScenicById(@PathVariable long scenicId) {
        //构造条件查询器，构造查询景点id条件
        QueryWrapper<Scenic> wrapper = new QueryWrapper<>();
        wrapper.eq("id",scenicId);

        Scenic result = scenicService.getOne(wrapper);

        if (result == null) {
            return R.error("景点不存在");
        }

        return R.success("景点查询成功", result);

    }
// user/{id}

    @GetMapping("/index/{searchContent}")
    public R getScenicSearchContent(@PathVariable String searchContent, String name) {
        List<Scenic> result = scenicService.search(searchContent);

        if (result == null) {
            return R.error("景点不存在");
        }

        return R.success("景点查询成功", result);

    }


}
