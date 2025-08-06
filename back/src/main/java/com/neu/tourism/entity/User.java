package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
@TableName("user")
public class User {
    @TableId(value = "userId",type = IdType.AUTO)
    private Long userId;
    @TableField("userName")
    private String userName;
    @TableField("avatarUrl")
    private String avatarUrl;
    @TableField("password")
    private String password;
    @TableField("sex")
    private int sex;
    @TableField("email")
    private String email;
    @TableField("phone")
    private long phone;
    @TableField("province")
    private String province;
    @TableField("role")
    private int role ;
    @TableField("agencyId")
    private Long agencyId ;

//    public User(UserVO userVO) {
//        this.userId = userVO.getUserId();
//        this.userName=(userVO.getUserName());
//        this.avatarUrl=(userVO.getAvatarUrl());
//        this.password=(userVO.getPassword());
//        this.sex=(userVO.getSex());
//        this.email=(userVO.getEmail());
//        this.phone=(userVO.getPhone());
//        this.province=(userVO.getProvince());
//    }

}
