package com.neu.tourism.controller;

import cn.hutool.core.lang.UUID;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.neu.tourism.config.AliPayConfig;
import com.neu.tourism.entity.Subscription;
import com.neu.tourism.mapper.SubscriptionMapper;
import com.neu.tourism.service.impl.SubscriptionServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/alipay")
@Transactional(rollbackFor = Exception.class)
public class AliPayController {

    @Resource
    private AliPayConfig aliPayConfig;

    @Resource
    private SubscriptionMapper subscriptionMapper;

    @Resource
    private SubscriptionServiceImpl subscriptionService;
    private static final String GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
    private static final String FORMAT = "JSON";
    private static final String CHARSET = "utf-8";
    private static final String SIGN_TYPE = "RSA2";

    @GetMapping("/pay")
    //使用ResponseEntity让其不依赖于HttpServletRequest,Response
    public ResponseEntity<String> pay(
            @RequestParam String subject,
            @RequestParam String traceNo,
            @RequestParam double totalAmount,
            @RequestParam Long userId,
            @RequestParam Long agencyId,
            @RequestParam Long routeId,
            @RequestParam int price
    ) {
        try {
            AlipayClient alipayClient = new DefaultAlipayClient(GATEWAY_URL, aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(), FORMAT, CHARSET, aliPayConfig.getAlipayPublicKey(), SIGN_TYPE);
            //初始化请求
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setNotifyUrl(aliPayConfig.getNotifyUrl());
            //格式化组装请求内容
            String bizContent = String.format(
                    "{\"out_trade_no\":\"%s\","
                            + "\"total_amount\":\"%s\","
                            + "\"subject\":\"%s\","
                            + "\"product_code\":\"FAST_INSTANT_TRADE_PAY\","
                            + "\"passback_params\":\"%s\"}",
                    traceNo,
                    String.valueOf(totalAmount),
                    subject,
                    URLEncoder.encode(String.format("userId=%d&agencyId=%d&routeId=%d&price=%d", userId, agencyId, routeId, price), "UTF-8")
            );

            request.setBizContent(bizContent);
            request.setReturnUrl("http://localhost:5173/line/list");

            String form = alipayClient.pageExecute(request).getBody();

            return ResponseEntity.ok()
                    .contentType(MediaType.TEXT_HTML)
                    .body(form);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while processing your request.");
        }
    }
//    HttpServletRequest替换为@RequestBody Map<String, String> params
//    Spring 自动将传入的 JSON 或表单数据反序列化为 Map
@PostMapping(value = "/notify", consumes = "application/x-www-form-urlencoded")
public ResponseEntity<String> payNotify(@RequestParam MultiValueMap<String, String> params) {
    try {
        Map<String, String> paramsMap = params.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().get(0)
                ));

        if ("TRADE_SUCCESS".equals(paramsMap.get("trade_status"))) {
            System.out.println("=========支付宝异步回调========");
            boolean signVerified = AlipaySignature.rsaCheckV1(
                    paramsMap,
                    aliPayConfig.getAlipayPublicKey(),
                    CHARSET,
                    SIGN_TYPE
            );

            if (signVerified) {
                String tradeNo = paramsMap.get("out_trade_no");
                String gmtPayment = paramsMap.get("gmt_payment");
                String alipayTradeNo = paramsMap.get("trade_no");

                //解码数据passbackParams
                String passbackParams = paramsMap.get("passback_params");
//                System.out.println("Raw passback_params: " + passbackParams);

                if (passbackParams == null || passbackParams.isEmpty()) {
                    System.out.println("passback_params is null or empty");
                    return ResponseEntity.badRequest().body("Missing passback_params");
                }

                passbackParams = URLDecoder.decode(passbackParams, "UTF-8");
                System.out.println("Decoded passback_params: " + passbackParams);
                //处理passbackMap
                Map<String, String> passbackMap = Arrays.stream(passbackParams.split("&"))
                        .map(s -> s.split("="))
                        .collect(Collectors.toMap(a -> a[0], a -> a.length > 1 ? a[1] : ""));

                System.out.println("Parsed passback_params: " + passbackMap);
                //原生pareseXXX不行
                Long userId = parseLongSafely(passbackMap.get("userId"), "userId");
                Long agencyId = parseLongSafely(passbackMap.get("agencyId"), "agencyId");
                Long routeId = parseLongSafely(passbackMap.get("routeId"), "routeId");
                int price = parseIntSafely(passbackMap.get("price"), "price");

                System.out.println("交易名称: " + paramsMap.get("subject"));
                System.out.println("交易状态: " + paramsMap.get("trade_status"));
                System.out.println("支付宝交易凭证号: " + alipayTradeNo);
                System.out.println("商户订单号: " + tradeNo);
                System.out.println("交易金额: " + paramsMap.get("total_amount"));
                System.out.println("买家在支付宝唯一id: " + paramsMap.get("buyer_id"));
                System.out.println("买家付款时间: " + gmtPayment);
                System.out.println("买家付款金额: " + paramsMap.get("buyer_pay_amount"));
                System.out.println("XXXXx数据库数据XXXXXX");
                System.out.println("用户ID: " + userId);
                System.out.println("代理商ID: " + agencyId);
                System.out.println("路线ID: " + routeId);
                System.out.println("价格: " + price);

                // 新建订阅记录并设为已支付
                Subscription subscription = new Subscription();
                subscription.setTradeNo(alipayTradeNo);
//                subscription.setId(Long.valueOf(tradeNo));
                subscription.setStatus("用户支付");
                subscription.setUserId(userId);
                subscription.setAgencyId(agencyId);
                subscription.setRouteId(routeId);
                subscription.setPrice(price);
                subscriptionService.save(subscription);

                return ResponseEntity.ok("success");
            } else {
                return ResponseEntity.badRequest().body("fail");
            }
        }
        return ResponseEntity.ok("success");
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError().body("An error occurred while processing your request: " + e.getMessage());
    }
}
    //double price还是int price?
    @PostMapping("/refund")
    public ResponseEntity<String> refund(
            @RequestParam String trade_no,
            @RequestParam double price
    ) {
        try {
            AlipayClient alipayClient = new DefaultAlipayClient(GATEWAY_URL, aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(), FORMAT, CHARSET, aliPayConfig.getAlipayPublicKey(), SIGN_TYPE);

            AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
            // 生成唯一退款请求号（UUID避免重复）
            String out_request_no = UUID.randomUUID().toString().replace("-", "");
            request.setBizContent(String.format("{\"trade_no\":\"%s\","
                    + "\"refund_amount\":\"%.2f\","
                    + "\"out_request_no\":\"%s\"}", trade_no, price, out_request_no));
            request.setNotifyUrl(aliPayConfig.getNotifyUrl());

            // 1. 先发起退款请求
            AlipayTradeRefundResponse response = alipayClient.execute(request);
            if (!response.isSuccess()) {
                throw new RuntimeException("支付宝退款失败：" + response.getMsg());
            }

            // 2. 退款成功后再更新订单状态
            UpdateWrapper<Subscription> updateWrapper = new UpdateWrapper<>();
            updateWrapper.eq("tradeNo", trade_no).set("status", "金额退回");
            boolean r = subscriptionService.update(updateWrapper);
            if (!r) {
                throw new RuntimeException("订单状态更新失败");
            }

            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("退款失败：" + e.getMessage());
        }
    }

    private Long parseLongSafely(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            System.out.println(fieldName + " is null or empty");
            return null;
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            System.out.println("Failed to parse " + fieldName + ": " + value);
            return null;
        }
    }

    private int parseIntSafely(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            System.out.println(fieldName + " is null or empty");
            return 0;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            System.out.println("Failed to parse " + fieldName + ": " + value);
            return 0;
        }
    }
}