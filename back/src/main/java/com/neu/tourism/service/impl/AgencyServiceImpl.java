package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.Agency;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.mapper.AgencyMapper;
import com.neu.tourism.mapper.ChatListMapper;
import com.neu.tourism.service.AgencyService;
import com.neu.tourism.service.ChatListService;
import com.neu.tourism.vo.AgencyVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AgencyServiceImpl extends ServiceImpl<AgencyMapper, Agency> implements AgencyService {
    @Resource
    private AgencyMapper agencyMapper;
    @Override
    public List<AgencyVO> getAllAgencies() {
        return agencyMapper.getAllAgencies();
    }

    @Override
    public List<AgencyVO> getAgenciesByName(String name) {
        return agencyMapper.getAgenciesByName(name);
    }

    @Override
    public Page<AgencyVO> getAllAgenciesPage(Integer pageNum, Integer pageSize) {
        Page<Agency> page = new Page<>(pageNum, pageSize);
        return agencyMapper.getAllAgenciesPage(page);
    }

    @Override
    public Page<AgencyVO> getAgenciesByNamePage(Integer pageNum, Integer pageSize, String name) {
        Page<Agency> page = new Page<>(pageNum, pageSize);
        return agencyMapper.getAgenciesByNamePage(page, name);
    }


}
