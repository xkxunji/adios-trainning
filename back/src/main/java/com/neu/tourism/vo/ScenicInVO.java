package com.neu.tourism.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;
@Data
public class ScenicInVO {
    private Long id;

    private String name;

    private String address;

    private String phone;
//    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private LocalTime start;
//    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private LocalTime end;

    private String imgUrl1;

    private String imgUrl2;

    private String imgUrl3;

    private String imgUrl4;

    private String description;

    private String website;
}
