package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.Subscription;
import com.neu.tourism.vo.SubscriptionVO;

import java.util.List;

public interface SubscriptionService extends IService<Subscription> {

    Page<SubscriptionVO> findByAgencyId(Long agencyId, Integer pageNum, Integer pageSize);

    List<SubscriptionVO> getUserSubscriptionList(Long userId);


    Page<SubscriptionVO> findByQuery(Long agencyId, Integer pageNum, Integer pageSize, Long userId);
}
