package com.neu.tourism.controller;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neu.tourism.entity.Agency;
import com.neu.tourism.entity.Subscription;
import com.neu.tourism.entity.User;
import com.neu.tourism.service.AgencyService;
import com.neu.tourism.service.SubscriptionService;
import com.neu.tourism.service.UserService;
import com.neu.tourism.springsecurity.LoginUserDetails;
import com.neu.tourism.springsecurity.RedisClient;
import com.neu.tourism.utils.JwtUtils;
import com.neu.tourism.utils.R;
import com.neu.tourism.vo.SubscriptionVO;
import com.neu.tourism.vo.UserVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;
    @Resource
    private SubscriptionService subscriptionService;
    @Resource
     private AgencyService agencyService;
    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private RedisClient redisClient;
    @Resource
    private PasswordEncoder passwordEncoder;
    /**
     * 登录
     * @param loginName
     * @param password
     * @return
     */
    @PostMapping("/login")
    public R login(String loginName, String password, HttpServletRequest request) {

        String token_ = request.getHeader("Token");
        if(StringUtils.hasText(token_)){
            String claim = JwtUtils.getClaim(token_);
            if(StringUtils.hasText(claim)){
                //校验是否是同一个账户
                if(loginName.equals(claim)){
                    //同一个账户,删除原来的登录状态
                    String key="login:token:"+token_;
                    redisClient.del(key);
                }
            }
        }


        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginName, password);

        try {
            Authentication authenticate = authenticationManager.authenticate(authenticationToken);
            if (Objects.isNull(authenticate)) {
                return R.error("认证失败,用户名或密码错误");
            }
            LoginUserDetails principal = (LoginUserDetails) authenticate.getPrincipal();
            if (Objects.isNull(principal)) {
                return R.error("认证失败,用户名或密码错误");
            }
            String json = JSONUtil.toJsonStr(principal);
            String token = JwtUtils.sign(principal.getUsername(), 1000 * 60 * 60 * 24 * 7L);//过期时间为7天
            redisClient.set("login:token:" + token, json, 1000 * 60 * 60 * 24 * 7L); //过期时间7天
            Map<String, Object> map = new HashMap<>();
            map.put("token", token);
            map.put("data",json);
            QueryWrapper<User> wrapper=new QueryWrapper<>();
            wrapper.eq("userName",loginName);
            User result = userService.getOne(wrapper);
            return R.success("认证成功", map,result);
        } catch (RuntimeException e) {
            e.printStackTrace();
            return R.error("认证失败,用户名或密码错误");
        }
    }



    /**
     * 注册
     * @param loginName
     * @param password
     * @return
     */
    @PostMapping("/register")
    public R register(String loginName, String password){
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("userName", loginName);
        //getOne方法比对数据库
        User result = userService.getOne(wrapper);
        if(result == null){
            User user = new User();
            user.setUserName(loginName);
            String encryptedPassword = passwordEncoder.encode(password);
            user.setPassword(encryptedPassword);
            userService.save(user);
            return R.success("注册成功");

        }else{
            return R.error("用户名已经存在");
        }
    }
    @PostMapping("/update")
    public R update(@RequestBody UserVO userVO){
        User updateEntity = new User();
        updateEntity.setUserId(userVO.getUserId());
        updateEntity.setUserName(userVO.getUserName());
        updateEntity.setAvatarUrl(userVO.getAvatarUrl());
        String encryptedPassword = passwordEncoder.encode(userVO.getPassword());
        updateEntity.setPassword(encryptedPassword);
        updateEntity.setSex(userVO.getSex());
        updateEntity.setEmail(userVO.getEmail());
        updateEntity.setPhone(userVO.getPhone());
        updateEntity.setProvince(userVO.getProvince());
        QueryWrapper<User> whereWrapper = new QueryWrapper<>();
        whereWrapper.eq("userId", updateEntity.getUserId());
        boolean result = userService.update(updateEntity, whereWrapper); // 调用 update 方法
        if(result){
            return R.error("更新成功");
        }else{
            return R.success("更新失败");
        }
    }
//    用户界面的subscription列表
@GetMapping("/userSubscriptionList/{userId}")
public R getUserSubscriptionList(@PathVariable Long userId){
    List<SubscriptionVO> subscriptionList = subscriptionService.getUserSubscriptionList(userId); // 调用 update 方法
    if(subscriptionList!= null){
        return R.success("查询成功",subscriptionList);
    }else{
        return R.error("查询失败");
    }
}
    @PostMapping("/userRequestRefund")
    public R userRequestRefund(@RequestBody SubscriptionVO subscriptionVO){
        Subscription subscription = new Subscription();
        subscription.setId(subscriptionVO.getId());
        subscription.setStatus("申请退款");
        subscription.setPrice(subscriptionVO.getPrice());
        subscription.setUserId(subscriptionVO.getUserId());
        subscription.setAgencyId(subscriptionVO.getAgencyId());
        subscription.setRouteId(subscriptionVO.getRouteId());
        QueryWrapper<Subscription> whereWrapper = new QueryWrapper<>();
        whereWrapper.eq("id", subscription.getId());
        boolean result = subscriptionService.update(subscription, whereWrapper); // 调用 update 方法
        if(result){
            return R.success("更新成功");
        }else{
            return R.error("更新失败");
        }
    }
    @GetMapping("/getAgencyNameById/{agencyId}")
    public R getAgencyNameById(@PathVariable Long agencyId){
        QueryWrapper<Agency> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", agencyId);
        Agency agency = agencyService.getOne(queryWrapper);
        if((agency.getName()) != null){
            return R.success("查询成功",agency.getName());
        }else{
            return R.error("商家名称不存在");
        }
    }
}