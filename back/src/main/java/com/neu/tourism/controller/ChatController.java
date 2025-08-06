package com.neu.tourism.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.ChatList;
import com.neu.tourism.entity.ChatMessage;
import com.neu.tourism.service.ChatListService;
import com.neu.tourism.service.ChatMessageService;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.ChatListVO;
import jakarta.annotation.Resource;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ChatController {
    @Resource
    private SimpMessagingTemplate messagingTemplate;
    
    @Resource
    private ChatListService chatListService;

    @Resource
    private ChatMessageService chatMessageService;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessage chatMessage) {
//        System.out.println("哈哈哈");
        //添加消息到数据库
        System.out.println(chatMessage);
        ChatMessage addChatMessage = new ChatMessage();
        addChatMessage.setClientId(chatMessage.getClientId());
        addChatMessage.setTargetId(chatMessage.getTargetId());
        addChatMessage.setContent(chatMessage.getContent());
        addChatMessage.setClientName(chatMessage.getClientName());
        addChatMessage.setTargetName(chatMessage.getTargetName());
        chatMessageService.save(addChatMessage);
        chatMessage.setType(ChatMessage.MessageType.CHAT);
        messagingTemplate.convertAndSend("/topic/public", chatMessage);
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload ChatMessage chatMessage) {
        chatMessage.setContent(chatMessage.getClientName() + " joined the chat");
        chatMessage.setType(ChatMessage.MessageType.JOIN);
        messagingTemplate.convertAndSend("/topic/public", chatMessage);
    }

    @MessageMapping("/chat.removeUser")
    public void removeUser(@Payload ChatMessage chatMessage) {
        chatMessage.setContent(chatMessage.getClientName() + " left the chat");
        chatMessage.setType(ChatMessage.MessageType.LEAVE);
        messagingTemplate.convertAndSend("/topic/public", chatMessage);
    }

    //    获取用户的聊天列表
    @GetMapping("/chat/listByUserId/{id}")
    public R getChatListByUserClientId(@PathVariable Long id) {
        List<ChatListVO> chatList = chatListService.getChatListByUserId(id);
        return R.success("获取用户聊天列表成功",chatList);
    }
    //    获取商家的聊天列表
    @GetMapping("/chat/listByAgencyClientId/{id}")
    public R getChatListByAgencyClientId(@PathVariable Long id) {
        List<ChatListVO> chatList = chatListService.getChatListByAgencyClientId(id);
        return R.success("获取商家聊天列表成功",chatList);
    }
    //    获取两个人之间聊天记录
    @GetMapping("/chat/message/{id1}/{id2}")
    public R getMessageListByTwoId(@PathVariable Long id1, @PathVariable Long id2) {
        List<ChatMessage> chatMessage = chatMessageService.getMessageListByTwoId(id1,id2);
        return R.success("获取当前聊天记录",chatMessage);
    }
    //    插入聊天记录
    @PostMapping("/chat/add/message")
    public R AddMessage(@RequestBody ChatMessage chatMessage) {
        boolean back = chatMessageService.save(chatMessage);
        if(back){
            return R.success("插入聊天记录成功");
        }else{
            return R.error("插入聊天记录失败");
        }
    }
    //根据agencyId反查agencyClientId
    @GetMapping("/chat/findAgencyClientId/{agencyId}")
    public R findAgencyClientId(@PathVariable Long agencyId) {
        Long clientId = chatListService.findAgencyClientId(agencyId);
        return R.success("查找成功",clientId);
    }

    @PostMapping("/chat/add/chatList")
    public R addChatList(@RequestBody ChatList chatList) {
        QueryWrapper<ChatList> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .eq("agencyId", chatList.getAgencyId())
                .eq("agencyClientId", chatList.getAgencyClientId())
                .eq("userId", chatList.getUserId())
                .eq("userClientId", chatList.getUserClientId())
        ;
        List<ChatList> findChatList = chatListService.list(queryWrapper);
        //如果存在不插入
        boolean back = false;
        if (!findChatList.isEmpty()) {
            R.success("聊天列表已存在,不插入");
        }

        //如果不存在就插入
        else {
            back = chatListService.save(chatList);
        }
            if (back) {
                return R.success("插入聊天列表成功");
            } else {
                return R.error("插入聊天列表失败");
            }
    }
}