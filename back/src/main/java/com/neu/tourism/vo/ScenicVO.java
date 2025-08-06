package com.neu.tourism.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ScenicVO {
    private Long id;

    private String name;

    private String address;

    private String phone;
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private LocalDateTime start;
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private LocalDateTime end;

    private String imgUrl1;

    private String imgUrl2;

    private String imgUrl3;

    private String imgUrl4;

    private String description;

    private String website;

}
