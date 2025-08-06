package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_visited_routes")
public class UserVisitedRoutes {
    @TableId(value = "id",type = IdType.AUTO)
    private String id;
    @TableField("userId")
    private String userId;
    @TableField("routeId")
    private String routeId;


}
