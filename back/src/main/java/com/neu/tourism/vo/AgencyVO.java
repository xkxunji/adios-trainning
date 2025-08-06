package com.neu.tourism.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
public class AgencyVO {
    private Long agencyId;

    private String agencyName;

    private Long userId;

    private String userName;
}
