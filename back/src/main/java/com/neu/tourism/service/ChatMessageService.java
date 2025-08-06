package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.ChatMessage;

import java.util.List;


public interface ChatMessageService extends IService<ChatMessage>{

    List<ChatMessage> getMessageListByTwoId(Long id1, Long id2);

}
