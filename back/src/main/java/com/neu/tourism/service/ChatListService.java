package com.neu.tourism.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.entity.ChatMessage;
import com.neu.tourism.vo.ChatListVO;

import java.util.List;

public interface ChatListService extends IService<ChatList> {

    List<ChatListVO> getChatListByUserId(Long id);

    List<ChatListVO> getChatListByAgencyClientId(Long id);


    Long findAgencyClientId(Long agencyId);
}
//public interface ReviewService extends IService<Review> {
//    List<ReviewVO> findByScenicId(long scenicId);
//}



