package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("agency")
public class Agency {
    @TableId(value = "id", type = IdType.AUTO)
    private Long agencyId;
    @TableField(value = "name")
    private String name;
}
