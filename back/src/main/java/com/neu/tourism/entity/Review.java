package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.neu.tourism.vo.ReviewVO;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("review")
public class Review {
    @TableId(value = "reviewId",type = IdType.AUTO)
    private Long reviewId;
    @TableField(value = "userId")
    private Long userId;
    @TableField(value = "scenicId")
    private Long scenicId;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "time")
    private LocalDate time;
    @TableField("content")
    private String content;
    @TableField("point")
    private int point;
    @TableField("imageUrl1")
    private String imageUrl1;
    @TableField("imageUrl2")
    private String imageUrl2;
    @TableField("imageUrl3")
    private String imageUrl3;

    public Review(ReviewVO reviewVO) {
        this.userId = reviewVO.getUserId();
        this.scenicId = reviewVO.getScenicId();
        this.time = reviewVO.getTime();
        this.content = reviewVO.getContent();
        this.point = reviewVO.getPoint();
        this.imageUrl1 = reviewVO.getImageUrl1();
        this.imageUrl2 = reviewVO.getImageUrl2();
        this.imageUrl3 = reviewVO.getImageUrl3();
    }
}
