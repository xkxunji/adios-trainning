package com.neu.tourism.controller.agencyController;


import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neu.tourism.entity.Credential;
import com.neu.tourism.entity.Subscription;
import com.neu.tourism.entity.User;
import com.neu.tourism.service.CredentialService;
import com.neu.tourism.service.SubscriptionService;

import com.neu.tourism.service.UserService;
import com.neu.tourism.utils.R;
import com.neu.tourism.utils.AESUtil;
import com.neu.tourism.utils.RandomNumberGenerator;
import com.neu.tourism.vo.AgencyVO;
import com.neu.tourism.vo.SubscriptionVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import javax.crypto.SecretKey;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/agency/subscription")
public class SubscriptionController {
    @Resource
    private SubscriptionService subscriptionService;
    @Resource
    private CredentialService credentialService;
    @Resource
    private UserService userService;
    //根据id查询订阅信息


//    @GetMapping("/{pageNum}/{pageSize}")
//    public R findByAgencyId(@PathVariable Integer pageNum, @PathVariable Integer pageSize) {
//        Page<AgencyVO> result = subscriptionService.getAllAgenciesPage(pageNum, pageSize);
//        return R.success("查询所有商家成功", result);
//    }
//    @GetMapping("/search/{pageNum}/{pageSize}/{name}")
//    public R getAgencyByNamePage(@PathVariable Integer pageNum, @PathVariable Integer pageSize, @PathVariable String name) {
//        Page<AgencyVO> result = subscriptionService.getAgenciesByNamePage(pageNum, pageSize, name);
//        return R.success("查询商家成功", result);
//    }

    @GetMapping("/findByAgencyId/{agencyId}/{pageNum}/{pageSize}")
    public R findByAgencyId(@PathVariable("agencyId") Long agencyId , @PathVariable("pageNum") Integer pageNum, @PathVariable("pageSize") Integer pageSize) {
        Page<SubscriptionVO> result = subscriptionService.findByAgencyId(agencyId, pageNum, pageSize);
        return R.success("查询所有订阅成功", result);
    }

    @GetMapping("/findByQuery/{agencyId}/{pageNum}/{pageSize}/{nameQuery}")
    public R findByQuery(@PathVariable("agencyId") Long agencyId , @PathVariable("pageNum") Integer pageNum, @PathVariable("pageSize") Integer pageSize, @PathVariable("nameQuery") String nameQuery) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("userName",nameQuery);
        User user =userService.getOne(queryWrapper);
        Long userId = user.getUserId();
        if (user == null){
            return R.error("用户不存在");
        }
        else {
            Page<SubscriptionVO> result = subscriptionService.findByQuery(agencyId, pageNum, pageSize, userId);
            return R.success("条件查询订阅成功", result);
        }

    }

    //根据id查询订阅信息
    @PostMapping("/changeStatus/pass/{subscriptionId}")
    public R changeStatusPass(@PathVariable("subscriptionId") Long subscriptionId) throws Exception {
        UpdateWrapper<Subscription> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", subscriptionId).set("status", "审核通过");
        boolean r = subscriptionService.update(updateWrapper);
        System.out.println("修改订阅订单为审核通过状态结果："+r);
        if (r) {
            //初始化订单的八位验证码
            String originData = RandomNumberGenerator.generateRandomNumber();
//            System.out.println("生成的原始数据为："+originData);
            SecretKey key = AESUtil.generateKey();
//            String keyStr = String.valueOf(key);
            String keyStr = Base64.getEncoder().encodeToString(key.getEncoded());
//            System.out.println("AES密钥: " + keyStr);
            String encryptedData = AESUtil.encrypt(originData, key);
//            System.out.println("加密后数据:"+encryptedData);
            String decryptedData = AESUtil.decrypt(encryptedData, key);
//            System.out.println("解密后数据:"+decryptedData);
//            保存数据
            QueryWrapper<Credential> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("id", subscriptionId);
            Credential newCredential = new Credential();
            newCredential.setSubscriptionId(subscriptionId);
            newCredential.setOriginalData(originData);
            newCredential.setEncryptedData(encryptedData);
            newCredential.setKeyStr(keyStr);
            boolean r2 = credentialService.save(newCredential);
            System.out.println("保存凭证结果："+r2);
            return R.success("修改成功");
        } else {
            return R.error("修改失败");
        }
    }
    //用户查询订阅订单的验证码
    @GetMapping("/getEncryptedData/{subscriptionId}")
        public R getEncryptedData(@PathVariable("subscriptionId") Long subscriptionId){
            QueryWrapper<Credential> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("subscriptionId", subscriptionId);
            Credential credential = credentialService.getOne(queryWrapper);
            if (credential != null) {
                return R.success("查询成功",credential.getEncryptedData());
            } else {
                return R.error("查询失败");
            }
        }

//    核销验证订阅订单

    @PostMapping("/check/{subscriptionId}")
        public R check(@PathVariable("subscriptionId") Long subscriptionId, @RequestBody Map<String,String> checkCode) throws Exception {
        System.out.println("核销订阅订单的验证码："+checkCode);
            String checkCodeStr = checkCode.get("checkCode");
        System.out.println("核销订阅订单的验证码："+checkCodeStr);
            QueryWrapper<Credential> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("subscriptionId", subscriptionId);
            Credential credential = credentialService.getOne(queryWrapper);
            if (credential != null) {
                //获取原始数据
                String originalData = credential.getOriginalData();
                //解密当前密文(当前密文+数据库密钥)
//                String.valueOf()只是存了名字javax.xxx而不是xsaujsd==
                String decryptedData = AESUtil.decrypt(checkCodeStr, AESUtil.stringToSecretKey(credential.getKeyStr()));;
                System.out.println("解密后的数据："+decryptedData);
                System.out.println("数据是否匹配："+decryptedData.equals(originalData));
                if (decryptedData.equals(originalData)) {
                    UpdateWrapper<Subscription> updateWrapper = new UpdateWrapper<>();
                    updateWrapper.eq("id", subscriptionId).set("status", "已完成");
                    boolean r = subscriptionService.update(updateWrapper);
                    System.out.println("核销订阅订单结果："+r);
                    if (r) {
                        return R.success("核销成功");
                    } else {
                        return R.error("核销失败");
                    }
                } else {
                    return R.error("验证码错误");
                }
            } else {
                return R.error("查询失败");
            }
    }
    @PostMapping("/userRequestRefund/{subscriptionId}")
    public R userRequestRefund(@PathVariable("subscriptionId") Long subscriptionId) {
        UpdateWrapper<Subscription> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", subscriptionId).set("status", "申请退款");
        boolean r = subscriptionService.update(updateWrapper);
        System.out.println("用户申请退款结果："+r);
        if (r) {
            return R.success("申请成功");
        } else {
            return R.error("申请失败");
        }
    }

}
