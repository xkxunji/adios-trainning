package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("route_station")
public class RouteStation {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    @TableField("routeId")
    private Long routeId;
    @TableField("scenicId")
    private Long scenicId;
    @TableField("routeSequence")
    private int routeSequence;

}
