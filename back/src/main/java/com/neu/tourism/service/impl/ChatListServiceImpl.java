package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.mapper.ChatListMapper;
import com.neu.tourism.service.ChatListService;
import com.neu.tourism.vo.ChatListVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatListServiceImpl extends ServiceImpl<ChatListMapper, ChatList> implements ChatListService {
//    public class ReviewServiceImpl extends ServiceImpl<ReviewMapper, Review> implements ReviewService
    @Resource
    private  ChatListMapper chatListMapper;

    @Override
    public List<ChatListVO> getChatListByUserId(Long id) {
        return chatListMapper.getChatListByUserId(id);
    }

    @Override
    public List<ChatListVO> getChatListByAgencyClientId(Long id) {
        return chatListMapper.getChatListByAgencyClientId(id);
    }

    @Override
    public Long findAgencyClientId(Long agencyId) {
        return chatListMapper.findAgencyClientId(agencyId);
    }

}


