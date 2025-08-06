package com.neu.tourism.service;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.Agency;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.vo.AgencyVO;

import java.util.List;

public interface AgencyService extends IService<Agency> {
    List<AgencyVO> getAllAgencies();

    List<AgencyVO> getAgenciesByName(String name);


    Page<AgencyVO> getAllAgenciesPage(Integer pageNum, Integer pageSize);

    Page<AgencyVO> getAgenciesByNamePage(Integer pageNum, Integer pageSize, String name);
}
