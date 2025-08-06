package com.neu.tourism.utils;

import com.aliyun.oss.ClientException;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.aliyun.oss.model.VoidResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.InputStream;


/**
 * @author wang
 * @desc AliOssUtils
 * @date 2024/9/14 9:30
 * @version 1.0.0
 */

@Component
public class AliOssUtils{


    @Value("${aliyun.oss.endpoint}")
    private String endpoint;

    @Value("${aliyun.oss.access-key-id}")
    private String accessKeyId;

    @Value("${aliyun.oss.access-key-secret}")
    private String accessKeySecret;

    @Value("${aliyun.oss.bucket-name}")
    private String bucketName;
    public String uploadFile(String objectName, InputStream in) throws Exception {
        // 创建OSSClient实例（使用注入的配置）
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        String url = "";
        try {
            PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, objectName, in);
            PutObjectResult result = ossClient.putObject(putObjectRequest);
            // 拼接文件访问URL（注意：endpoint可能带https://，需处理）
            String endpointHost = endpoint.replace("https://", "").replace("http://", "");
            url = "https://" + bucketName + "." + endpointHost + "/" + objectName;
        } catch (ClientException ce) {
            System.out.println("客户端异常：" + ce.getMessage());
            throw ce;  // 抛出异常让上层处理
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();  // 务必关闭客户端
            }
        }
        return url;
    }

    /**
     * 删除文件（非静态方法）
     */
    public Integer delFile(String fileName) {
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        try {
            VoidResult voidResult = ossClient.deleteObject(bucketName, fileName);
            return 200;  // 成功返回200
        } catch (OSSException oe) {
            System.out.println("OSS异常：" + oe.getErrorMessage());
        } catch (ClientException ce) {
            System.out.println("客户端异常：" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
        return 400;  // 失败返回400
    }
}