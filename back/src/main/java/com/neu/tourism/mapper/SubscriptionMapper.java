package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neu.tourism.entity.Subscription;
import com.neu.tourism.vo.SubscriptionVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SubscriptionMapper extends BaseMapper<Subscription> {


    Page<SubscriptionVO> findByAgencyId(Page<SubscriptionVO> page, Long agencyId);

    List<SubscriptionVO> getUserSubscriptionList(Long userId);

    Page<SubscriptionVO> findByQuery(Page<SubscriptionVO> page, Long agencyId, Long userId);
}
