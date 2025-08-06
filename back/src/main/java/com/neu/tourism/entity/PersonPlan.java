package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@TableName("person_plan")
@AllArgsConstructor
@NoArgsConstructor
public class PersonPlan {
    @TableId(value = "personPlanId",type = IdType.AUTO)
    private Long personPlanId;
    @TableField(value = "name")
    private String name;
    @TableField(value = "description")
    private String description;
    @TableField(value = "userId")
    private Long userId;

    public PersonPlan(String name, String description, Long userId) {
        this.name = name;
        this.description = description;
        this.userId = userId;
    }
}
