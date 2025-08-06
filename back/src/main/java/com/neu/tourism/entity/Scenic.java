package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@TableName("scenic")
public class Scenic {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    @TableField(value = "name")
    private String name;
    @TableField(value = "address")
    private String address;
    @TableField(value = "phone")
    private String phone;
    @TableField(value = "start")
    @JsonFormat(pattern = "HH:mm")
    private LocalTime start;
//    LocalDateTime有日期，没日期就是LocalTime可以适配HH:mm
    @TableField(value = "end")
    @JsonFormat(pattern = "HH:mm")
    private LocalTime end;
    @TableField(value = "imgUrl1")
    private String imgUrl1;
    @TableField(value = "imgUrl2")
    private String imgUrl2;
    @TableField(value = "imgUrl3")
    private String imgUrl3;
    @TableField(value = "imgUrl4")
    private String imgUrl4;
    @TableField(value = "description")
    private String description;
    @TableField(value = "website")
    private String website;


}
