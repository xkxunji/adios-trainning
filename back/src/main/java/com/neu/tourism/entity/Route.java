package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@TableName("route")
@AllArgsConstructor
@NoArgsConstructor
public class Route {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    @TableField(value = "routeName")
    private String routeName;
    @TableField(value = "price")
    private int price;
    @TableField(value = "tag1")
    private String tag1;
    @TableField(value = "tag2")
    private String tag2;
    @TableField(value = "tag3")
    private String tag3;
    @TableField(value = "descriptions")
    private String descriptions;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "startTime")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "endTime")
    private LocalDateTime endTime;
    @TableField(value = "imageUrl")
    private String imageUrl;
    @TableField(value = "agencyId")
    private Long agencyId;

    public Route(String routeName, int price, String tag1, String tag2, String tag3, String descriptions, LocalDateTime startTime, LocalDateTime endTime, String imageUrl, Long agencyId) {
        this.routeName = routeName;
        this.price = price;
        this.tag1 = tag1;
        this.tag2 = tag2;
        this.tag3 = tag3;
        this.descriptions = descriptions;
        this.startTime = startTime;
        this.endTime = endTime;
        this.imageUrl = imageUrl;
        this.agencyId = agencyId;
    }
}
