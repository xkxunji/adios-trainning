package com.neu.tourism.ExceptionHandler;

import com.alipay.api.AlipayApiException;
import com.neu.tourism.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public R handleException(Exception e) {
        // 记录异常日志
        log.error("系统异常：", e);
        return R.error("服务器内部错误，请稍后重试");
    }

    // 针对特定异常的处理（如支付宝异常）
    @ExceptionHandler(AlipayApiException.class)
    public R handleAlipayException(AlipayApiException e) {
        log.error("支付宝接口异常：", e);
        return R.error("支付相关操作失败：" + e.getMessage());
    }
}