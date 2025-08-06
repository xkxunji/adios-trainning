package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "chat_message")
public class ChatMessage {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long clientId;
    private Long targetId;
    private String content;
    private String clientName;
    private String targetName;
    private MessageType type;

    public enum MessageType {
        CHAT, JOIN, LEAVE
    }

}