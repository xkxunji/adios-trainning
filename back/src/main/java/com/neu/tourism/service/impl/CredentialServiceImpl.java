package com.neu.tourism.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neu.tourism.entity.ChatMessage;
import com.neu.tourism.entity.Credential;
import com.neu.tourism.mapper.ChatMessageMapper;
import com.neu.tourism.mapper.CredentialMapper;
import com.neu.tourism.service.ChatMessageService;
import com.neu.tourism.service.CredentialService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class CredentialServiceImpl extends ServiceImpl<CredentialMapper, Credential> implements CredentialService {
    @Resource
    private CredentialMapper credentialMapper;

}
