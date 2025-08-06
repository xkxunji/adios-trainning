package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("subscription")
public class Subscription {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    @TableField(value = "userId")
    private Long userId;
    @TableField(value = "routeId")
    private Long routeId;
    @TableField(value = "agencyId")
    private Long agencyId;
    @TableField(value = "price")
    private int price;
    @TableField(value = "status")
    private String status;
    @TableField(value = "tradeNo")
    private String tradeNo;
}
