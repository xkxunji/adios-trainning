package com.neu.tourism.vo;

import lombok.Data;

@Data
public class SubscriptionVO {

    private Long id;

    private Long userId;

    private String userName;

    private Long routeId;

    private String routeName;

    private int price;

    private Long agencyId;

    private String agencyName;

    private String status;

    private String tradeNo;
}
