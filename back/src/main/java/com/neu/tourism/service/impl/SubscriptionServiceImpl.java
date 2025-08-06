package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.Subscription;
import com.neu.tourism.mapper.SubscriptionMapper;
import com.neu.tourism.service.SubscriptionService;
import com.neu.tourism.vo.SubscriptionVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionServiceImpl extends ServiceImpl<SubscriptionMapper, Subscription> implements SubscriptionService {
    @Resource
    private SubscriptionMapper subscriptionMapper;
    @Override
    public Page<SubscriptionVO> findByAgencyId(Long agencyId, Integer pageNum, Integer pageSize) {
        Page<SubscriptionVO> page = new Page<>(pageNum, pageSize);
        return subscriptionMapper.findByAgencyId(page, agencyId);
    }

    @Override
    public List<SubscriptionVO> getUserSubscriptionList(Long userId) {
        return subscriptionMapper.getUserSubscriptionList(userId);
    }

    @Override
    public Page<SubscriptionVO> findByQuery(Long agencyId, Integer pageNum, Integer pageSize, Long userId) {
        return subscriptionMapper.findByQuery(new Page<>(pageNum, pageSize), agencyId, userId);
    }
}
