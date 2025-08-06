package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.vo.ChatListVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface ChatListMapper extends BaseMapper<ChatList> {
    List<ChatListVO> getChatListByUserId(Long id);

    List<ChatListVO> getChatListByAgencyClientId(Long id);

    Long findAgencyClientId(Long agencyId);
}
