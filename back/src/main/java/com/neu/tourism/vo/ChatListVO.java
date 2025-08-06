package com.neu.tourism.vo;

import lombok.Data;
@Data
public class ChatListVO {

    private Long id;
    private Long agencyId;
    private Long agencyClientId;
    private Long userId;
    private Long userClientId;
    private String userName;
    private String agencyName;
}

