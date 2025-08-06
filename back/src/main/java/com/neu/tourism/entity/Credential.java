package com.neu.tourism.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("credential")
public class Credential {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    @TableField(value = "keyStr")
    private String keyStr;
    @TableField(value = "originalData")
    private String originalData;
    @TableField(value = "encryptedData")
    private String encryptedData;
    @TableField(value = "subscriptionId")
    private Long subscriptionId ;
}
