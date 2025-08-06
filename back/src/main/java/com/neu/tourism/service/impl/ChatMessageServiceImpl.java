package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.ChatMessage;
import com.neu.tourism.mapper.ChatMessageMapper;
import com.neu.tourism.service.ChatMessageService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatMessageServiceImpl extends ServiceImpl<ChatMessageMapper, ChatMessage> implements ChatMessageService {
        @Resource
        private ChatMessageMapper chatMessageMapper;
        @Override
        public List<ChatMessage> getMessageListByTwoId(Long id1, Long id2){
            return chatMessageMapper.getMessageListByTwoId(id1, id2);
        }
}