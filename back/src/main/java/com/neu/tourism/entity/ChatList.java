package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "chat_list")
public class ChatList {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long agencyId;
    private Long agencyClientId;
    private Long userId;
    private Long userClientId;
}