package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neu.tourism.entity.Agency;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.vo.AgencyVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface AgencyMapper extends BaseMapper<Agency> {
    List<AgencyVO> getAllAgencies();

    List<AgencyVO> getAgenciesByName(String name);

    Page<AgencyVO> getAllAgenciesPage(Page<Agency> page);

    Page<AgencyVO> getAgenciesByNamePage(Page<Agency> page, String name);
}
