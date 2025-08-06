package com.neu.tourism.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neu.tourism.entity.ChatMessage;
import com.neu.tourism.entity.Credential;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CredentialMapper extends BaseMapper<Credential> {
}
