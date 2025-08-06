package com.neu.tourism.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReviewVO {
    private Long reviewId;
    private Long userId;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "time")
    private LocalDate time;
    @TableField(value = "scenicId")
    private Long scenicId;
    private String content;
    private int point;
    private String imageUrl1;
    private String imageUrl2;
    private String imageUrl3;
    //联表属性
    private String userName;
    private String avatarUrl;
    private String province;
}
