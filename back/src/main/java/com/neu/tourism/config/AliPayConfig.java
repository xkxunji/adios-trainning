package com.neu.tourism.config;

import com.alipay.easysdk.factory.Factory;
import com.alipay.easysdk.kernel.Config;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Data
@Component
//读取yml文件中aliyun 开头的配置
@ConfigurationProperties(prefix = "aliyun")
public class AliPayConfig {
    private String appId;
    private String appPrivateKey;
    private String alipayPublicKey;
    private String notifyUrl;

//该注解让init()方法会在该类实例化完成后执行，用于初始化支付宝 SDK
    @PostConstruct
    public void init() {
        // 设置参数（全局只需设置一次）
        Config config = new Config();
        //通讯协议
        config.protocol = "https";
        //网关地址，sandbox为沙箱环境，生产环境换https://openapi.alipaydev.com/gateway.do
        config.gatewayHost = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
//        https://openapi-sandbox.dl.alipaydev.com/gateway.do
//        https://openapi.alipaydev.com/gateway.do
        //签名类型
        config.signType = "RSA2";
        config.appId = this.appId;
        //app私钥
        config.merchantPrivateKey = this.appPrivateKey;
        //alipay公钥
        config.alipayPublicKey = this.alipayPublicKey;
        //回调地址
        config.notifyUrl = this.notifyUrl;
        Factory.setOptions(config);
        System.out.println("=======支付宝SDK初始化成功=======");
    }
}
