package com.neu.tourism.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.Scenic;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ScenicMapper extends BaseMapper<Scenic> {

    List<Scenic> search(String searchContent);
}
