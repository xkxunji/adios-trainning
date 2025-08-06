package com.neu.tourism.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
public class UserVO {

    private Long userId;

    private String userName;

    private String avatarUrl;

    private String password;

    private int sex;

    private String email;

    private long phone;

    private String province;

    private int role;

    private Long agencyId;
}
