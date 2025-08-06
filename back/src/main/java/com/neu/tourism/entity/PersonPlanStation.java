package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("plan_station")
public class PersonPlanStation {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    @TableField(value = "scenicId")
    private Long scenicId;
    @TableField(value = "daySequence")
    private Long daySequence;
    @TableField(value = "planId")
    private Long planId;
}
